const http = require('node:http');
const { DatabaseSync } = require('node:sqlite');
const db = new DatabaseSync(process.env.DB_PATH || 'finance.sqlite');
db.exec(`CREATE TABLE IF NOT EXISTS transactions (id INTEGER PRIMARY KEY, type TEXT NOT NULL, category TEXT NOT NULL, note TEXT NOT NULL, cents INTEGER NOT NULL CHECK(cents > 0), created_at TEXT NOT NULL)`);
const server = http.createServer((req,res) => {
  const send = (status, data) => { res.writeHead(status, {'Content-Type':'application/json'}); res.end(JSON.stringify(data)); };
  if (req.url !== '/transactions') return send(404,{error:'Not found'});
  if (req.method === 'GET') return send(200,db.prepare('SELECT * FROM transactions ORDER BY id DESC').all());
  if (req.method !== 'POST') return send(405,{error:'Method not allowed'});
  let body=''; req.on('data',chunk => { body+=chunk; if(body.length>8192) req.destroy(); });
  req.on('end',()=> { try {
    const x=JSON.parse(body);
    if (!['INCOME','EXPENSE'].includes(x.type) || typeof x.category !== 'string' || !x.category.trim() || x.category.length>80 || typeof x.note !== 'string' || x.note.length>500 || !Number.isSafeInteger(x.cents) || x.cents <= 0 || x.cents > 100000000000) return send(400,{error:'Invalid transaction'});
    const result=db.prepare('INSERT INTO transactions (type,category,note,cents,created_at) VALUES (?,?,?,?,?)').run(x.type,x.category.trim(),x.note.trim(),x.cents,new Date().toISOString());
    send(201,{id:Number(result.lastInsertRowid)});
  } catch { send(400,{error:'Invalid JSON'}); } });
});
server.listen(process.env.PORT || 3000, process.env.HOST || '127.0.0.1',()=>console.log('Finance API listening'));
