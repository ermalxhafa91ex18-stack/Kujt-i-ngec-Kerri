package com.ermal11.kujtinegeckerri

import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 20, 38)
        window.navigationBarColor = android.graphics.Color.rgb(8, 20, 38)
        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webViewClient = WebViewClient()
        web.webChromeClient = WebChromeClient()
        web.loadDataWithBaseURL(
            "https://raw.githubusercontent.com/ermalxhafa91ex18-stack/Kujt-i-ngec-Kerri/main/",
            GAME_HTML, "text/html", "UTF-8", null
        )
        setContentView(web)
    }

    companion object {
        private val GAME_HTML = """
<!doctype html>
<html lang="sq"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no">
<style>
*{box-sizing:border-box}body{margin:0;background:#081426;color:#fff;font-family:Arial,sans-serif;min-height:100vh}
#splash{position:fixed;inset:0;background:#081426;z-index:10;display:flex;flex-direction:column;align-items:center;justify-content:center;padding:28px}#splash h2{font-size:30px;margin:0 0 18px}#splash .bar{width:100%;max-width:280px;height:8px;border-radius:8px;background:#27354e;overflow:hidden}#splash .fill{height:100%;width:0;background:#4091ff;transition:width .08s}#splash .pct{margin-top:10px;color:#fff;font-size:14px}#app{max-width:700px;margin:auto;padding:14px;min-height:100vh;display:flex;flex-direction:column}
header{text-align:center;padding:8px 0 14px}h1{font-size:25px;margin:0 0 5px} .sub{color:#9eb3cf;font-size:12px}
.scorebar{display:flex;justify-content:space-between;background:#12243d;border:1px solid #294261;border-radius:12px;padding:10px 14px;margin-bottom:14px;font-size:14px}
.table{position:relative;background:radial-gradient(ellipse,#17654d,#104535 72%,#0b3029);border:5px solid #76542e;border-radius:28px;padding:12px 8px;min-height:390px;display:grid;grid-template-rows:90px 1fr 90px;grid-template-columns:1fr;gap:8px;box-shadow:inset 0 0 25px #031b16}
.opponents{display:grid;grid-template-columns:1fr 1fr 1fr;grid-template-rows:76px 1fr;grid-template-areas:"empty top empty2" "left middle right";gap:6px;align-items:center}.player{position:relative;background:#10243bdc;border:1px solid #7890a0;border-radius:12px;padding:7px 5px;text-align:center;min-width:0;width:100%;max-width:112px;justify-self:center}.player.seat-top{grid-area:top}.player.seat-left{grid-area:left;align-self:center}.player.seat-right{grid-area:right;align-self:center}.player.active{border-color:#ffd166}.avatar{width:62px;height:62px;margin:0 auto 5px;border-radius:8px;border:2px solid #d5e3f4;background:linear-gradient(145deg,#365879,#172c49);display:flex;align-items:center;justify-content:center;font-size:38px;overflow:hidden}.player.seat-left .avatar,.player.seat-right .avatar{width:68px;height:68px;font-size:42px}.backrow{flex-wrap:wrap}.back{cursor:pointer;touch-action:manipulation}.back.pickable{border:2px solid #ffd166;box-shadow:0 0 8px #ffd166;animation:pulse 1s infinite}.back.disabled{opacity:.6;cursor:default}@keyframes pulse{50%{filter:brightness(1.5)}}
.player.active{outline:2px solid #ffd166;background:#273d55}.turn-marker{position:absolute;right:-9px;top:-9px;width:30px;height:30px;border-radius:50%;background:#ffd166;color:#17243a;border:2px solid #fff;display:flex;align-items:center;justify-content:center;font-size:16px;font-weight:900;box-shadow:0 0 12px #ffd166;z-index:2}.name{font-size:12px;font-weight:bold}.count{font-size:11px;color:#c4d4e8;margin-top:4px}
.backrow{display:flex;justify-content:center;gap:3px;margin-top:6px}.back{width:24px;height:35px;border-radius:4px;border:1px solid #d9e6f3;background:repeating-linear-gradient(45deg,#173f79,#173f79 3px,#e7edf5 4px,#e7edf5 5px)}
.center{text-align:center;color:#e4f1e9;font-size:13px;padding:10px}.turn{font-weight:bold;color:#ffe08a}
.bottom{margin-top:14px;background:#12243d;border:1px solid #294261;border-radius:14px;padding:12px}
.handtitle{display:flex;justify-content:space-between;font-size:13px;margin-bottom:10px}.hand{display:flex;flex-wrap:wrap;justify-content:center;gap:6px;min-height:104px}
.card{width:54px;height:80px;object-fit:contain;background:white;border-radius:5px;box-shadow:0 2px 6px #0008}
.action{width:100%;border:0;border-radius:12px;background:#2878dc;color:white;font-size:16px;font-weight:bold;padding:14px;margin-top:12px}
.action:disabled{opacity:.45}.message{text-align:center;color:#c4d4e8;font-size:12px;min-height:20px;margin-top:9px}
#start,#result{position:fixed;inset:0;background:#081426ee;display:flex;align-items:center;justify-content:center;padding:24px;z-index:5}
.panel{max-width:380px;width:100%;background:#142943;border:1px solid #45617f;border-radius:18px;padding:24px;text-align:center}
.panel h2{margin-top:0}.panel p{color:#bdcce0;line-height:1.5}
.hidden{display:none!important}.small{font-size:11px;color:#9eb3cf}
</style></head><body><div id="splash"><h2>Kujt i ngec Kerri</h2><div style="color:#c4d4e8;margin-bottom:14px">Loading...</div><div class="bar"><div class="fill" id="loadfill"></div></div><div class="pct" id="loadpct">0%</div></div><div id="app">
<header><h1>Kujt i ngec Kerri</h1><div class="sub">Kerri Maç · 4 lojtarë</div></header>
<div class="scorebar"><span>Pikët: <b id="score">50</b></span><span>Raundi: <b id="round">1</b></span><span id="status">Gati</span></div>
<div class="table">
<div class="opponents" id="opponents"></div>
<div class="center"><div id="turn" class="turn">Shtyp Fillo lojën</div><div id="hint">Hiq çiftet dhe shmang K♠</div></div>
<div class="player '+(turn===0?'active':'')+'" style="align-self:center;justify-self:center;min-width:120px;width:120px;grid-row:3">'+(turn===0?'<div class="turn-marker">D</div>':'')+'<div class="avatar">😎</div><div class="name">Ti</div><div class="count" id="mycount">0 letra</div></div>
</div>
<div class="bottom"><div class="handtitle"><b>Letrat e tua</b><span id="handcount">0</span></div><div class="hand" id="hand"></div>
<button class="action" id="draw" disabled>Fillo lojën</button><div class="message" id="message">Do të luash kundër 3 robotëve.</div></div>
</div>
<div id="start"><div class="panel"><h2>Kujt i ngec Kerri</h2><p>Hiq çiftet dhe mos mbet me Mbretin e Spathi (K♠).</p><button class="action" id="startbtn">Fillo lojën</button></div></div>
<div id="result" class="hidden"><div class="panel"><h2 id="resulttitle">Loja mbaroi</h2><p id="resulttext"></p><button class="action" id="again">Luaj përsëri</button></div></div>
<script>
let load=0;const loadTimer=setInterval(()=>{load=Math.min(100,load+2);document.getElementById('loadfill').style.width=load+'%';document.getElementById('loadpct').textContent=load+'%';if(load===100){clearInterval(loadTimer);setTimeout(()=>document.getElementById('splash').remove(),250)}},35);
const suits=['clubs','diamonds','hearts','spades'],ranks=['2','3','4','5','6','7','8','9','10','jack','queen','king','ace'];
const names=['Ti','Roboti 1','Roboti 2','Roboti 3'];let players=[],turn=0,score=50,round=1,busy=false,gameOver=false;
const base='images/';
const img=(c)=>base+c.rank+'_of_'+c.suit+'.svg';
function deck(){let d=[];for(const s of suits)for(const r of ranks)if(r!=='king'||s==='spades')d.push({rank:r,suit:s});return d.sort(()=>Math.random()-.5)}
function pairOut(hand){let removed=[];for(const r of ranks){let same=hand.filter(c=>c.rank===r);for(let i=0;i+1<same.length;i+=2){removed.push(same[i],same[i+1])}}return hand.filter(c=>!removed.includes(c))}
function startGame(){score=50;round=1;newRound();document.getElementById('start').classList.add('hidden')}
function newRound(){let d=deck();players=[{name:names[0],hand:[]},{name:names[1],hand:[]},{name:names[2],hand:[]},{name:names[3],hand:[]}];d.forEach((c,i)=>players[i%4].hand.push(c));players.forEach(p=>p.hand=pairOut(p.hand));turn=0;busy=false;gameOver=false;render();setMessage('Lojë e re! Tërhiq një letër nga Roboti 1.');setTurnText();document.getElementById('draw').textContent='Tërhiq një letër';document.getElementById('draw').disabled=false}
function setMessage(t){document.getElementById('message').textContent=t}
function setTurnText(){document.getElementById('turn').textContent=turn===0?'Radha jote':'Radha e '+names[turn];document.getElementById('hint').textContent=turn===0?'Prek një letër të mbuluar te lojtari i ndriçuar':'Robotët po luajnë automatikisht'}
function render(){document.getElementById('score').textContent=score;document.getElementById('round').textContent=round;document.getElementById('mycount').textContent=players[0].hand.length+' letra';document.getElementById('handcount').textContent=players[0].hand.length+' letra';document.getElementById('hand').innerHTML=players[0].hand.map(c=>'<img class="card" src="'+img(c)+'" alt="'+c.rank+' of '+c.suit+'">').join('');document.getElementById('opponents').innerHTML=players.slice(1).map((p,i)=>{let seat=['seat-top','seat-left','seat-right'][i];let canPick=turn===0&&!busy&&!gameOver&&previousAlive(0)===i+1;let faces=['🤖','🧑🏻','🧔🏻'];return '<div class="player '+seat+' '+(turn===i+1?'active':'')+'">'+(turn===i+1?'<div class="turn-marker">D</div>':'')+'<div class="avatar">'+faces[i]+'</div><div class="name">'+p.name+'</div><div class="count">'+p.hand.length+' letra</div><div class="backrow">'+Array.from({length:Math.min(5,p.hand.length)},(_,k)=>'<span class="back '+(canPick?'pickable':'disabled')+'" '+(canPick?'onclick="drawFrom('+(i+1)+',0)"':'')+'></span>').join('')+'</div></div>'}).join('');}
function nextAlive(from){for(let k=1;k<=4;k++){let i=(from+k)%4;if(players[i].hand.length>0)return i}return -1}
function previousAlive(to){for(let k=1;k<=4;k++){let i=(to-k+4)%4;if(players[i].hand.length>0)return i}return -1}
function checkEnd(){let alive=players.filter(p=>p.hand.length>0);if(alive.length<=1){gameOver=true;let loser=alive[0];let isUser=loser&&loser===players[0];if(isUser)score-=10;document.getElementById('resulttitle').textContent=isUser?'Humbje!':'Fitore!';document.getElementById('resulttext').textContent=isUser?'Mbetet K♠ te ti. Humbet 10 pikë. Pikët: '+score:(loser?loser.name+' mbeti me K♠. Ti fitove këtë raund!':'Raundi përfundoi.');document.getElementById('result').classList.remove('hidden');document.getElementById('draw').disabled=true;render();return true}return false}
function advance(){if(checkEnd())return;let n=nextAlive(turn);if(n<0)return;turn=n;render();setTurnText();if(turn!==0){busy=true;document.getElementById('draw').disabled=true;setMessage(names[turn]+' po zgjedh një letër...');setTimeout(aiTurn,850)}else{busy=false;document.getElementById('draw').disabled=false;setMessage('Radha jote. Prek një nga letrat e mbuluara te lojtari tjetër.')}}
function drawFrom(from,to){from=previousAlive(to);if(from<0||!players[from].hand.length)return;let idx=Math.floor(Math.random()*players[from].hand.length);let card=players[from].hand.splice(idx,1)[0];players[to].hand.push(card);let before=players[to].hand.length;players[to].hand=pairOut(players[to].hand);let paired=players[to].hand.length<before;render();setMessage(names[to]+' tërhoqi një letër '+(paired?'dhe krijoi një çift!':'pa krijuar çift.'));advance()}
function aiTurn(){if(gameOver)return;let from=previousAlive(turn);if(from<0){checkEnd();return}drawFrom(from,turn)}
document.getElementById('startbtn').onclick=startGame;
document.getElementById('draw').onclick=()=>{if(turn!==0||busy||gameOver)return;let from=previousAlive(0);if(from<1){setMessage('Nuk ka lojtar për të tërhequr letër.');return}drawFrom(from,0)};
document.getElementById('again').onclick=()=>{round++;document.getElementById('result').classList.add('hidden');newRound()};
</script></body></html>
        """.trimIndent()
    }
}
