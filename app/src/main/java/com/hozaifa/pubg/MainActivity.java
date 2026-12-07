<!doctype html>
<html lang="ar" dir="rtl">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>مولّد احتمالات رموز PUBG</title>
<style>
  body{font-family:system-ui,-apple-system,"Segoe UI",sans-serif;max-width:760px;margin:24px auto;padding:0 16px;background:#10151d;color:#eef3f8}
  h1{font-size:1.45rem} p{line-height:1.7;color:#c6d0dc}
  .card{background:#1b2532;border:1px solid #344253;border-radius:14px;padding:16px;margin:14px 0}
  label{display:block;margin:10px 0 6px}
  input,textarea,button{font:inherit;border-radius:9px;border:1px solid #526276;padding:10px;box-sizing:border-box}
  input,textarea{width:100%;background:#0f1722;color:#fff}
  textarea{min-height:130px;direction:ltr;text-align:left}
  button{background:#2e75c5;color:white;border:0;margin:8px 4px 0 0;cursor:pointer}
  button.secondary{background:#465568}
  #out{min-height:220px}
  small{color:#aab8c8}
</style>
</head>
<body>
<h1>مولّد احتمالات رموز PUBG (9 أرقام)</h1>
<p>هذه أداة لتوليد احتمالات عشوائية اعتماداً على البادئات التي ظهرت في الأكواد التي أدخلتها. لا تتنبأ بالكود الصحيح ولا تتحقق من صلاحيته داخل PUBG.</p>
<div class="card">
  <label for="prefixes">البادئات (أول 3 أرقام، افصل بينها بفاصلة)</label>
  <input id="prefixes" value="363,362,355">
  <label for="known">الأكواد التي زودتني بها — تُستثنى من التخمينات</label>
  <textarea id="known" spellcheck="false">363288557
362264661
363218083
363180396
362143126
363406709
363407709
363401709
363907709
363408809
363899179
363899279
363899379
355899479
363877179</textarea>
  <label for="count">عدد الاحتمالات المطلوبة (بحد أقصى 500)</label>
  <input id="count" type="number" min="1" max="500" value="50">
  <button id="generate">ولّد احتمالات</button>
  <button id="copy" class="secondary">نسخ النتائج</button>
  <button id="clear" class="secondary">مسح النتائج</button>
</div>
<div class="card">
  <label for="out">الاحتمالات الجديدة</label>
  <textarea id="out" readonly placeholder="ستظهر النتائج هنا..."></textarea>
  <small id="status">لم يتم التوليد بعد.</small>
</div>
<script>
const $ = id => document.getElementById(id);
function generate(){
  const prefixes = [...new Set($("prefixes").value.split(",").map(x=>x.trim()).filter(x=>/^\d{3}$/.test(x)))];
  if(!prefixes.length){$("status").textContent="أدخل بادئة صحيحة من 3 أرقام على الأقل.";return;}
  const known = new Set($("known").value.split(/\s+/).map(x=>x.trim()).filter(x=>/^\d{9}$/.test(x)));
  const count = Math.max(1,Math.min(500,Number($("count").value)||1));
  const found = new Set();
  // توزيع متساوٍ بين البادئات؛ الأرقام الستة اللاحقة عشوائية.
  let attempts=0, maxAttempts=count*1000;
  while(found.size<count && attempts<maxAttempts){
    const prefix=prefixes[Math.floor(Math.random()*prefixes.length)];
    const suffix=String(Math.floor(Math.random()*1000000)).padStart(6,"0");
    const code=prefix+suffix;
    if(!known.has(code)) found.add(code);
    attempts++;
  }
  $("out").value=[...found].join("\n");
  $("status").textContent=`تم توليد ${found.size} احتمالاً. هذه أرقام عشوائية وليست أكواداً مؤكدة أو مستخرجة من خوارزمية اللعبة.`;
}
$("generate").addEventListener("click",generate);
$("copy").addEventListener("click",async()=>{if(!$("out").value)return;$("out").select();try{await navigator.clipboard.writeText($("out").value);$("status").textContent="تم نسخ النتائج.";}catch(e){$("status").textContent="حدد النتائج وانسخها يدوياً."; }});
$("clear").addEventListener("click",()=>{$("out").value="";$("status").textContent="تم مسح النتائج.";});
</script>
</body>
</html>