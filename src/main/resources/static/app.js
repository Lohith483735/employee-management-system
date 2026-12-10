const $=id=>document.getElementById(id);
let employees=[],editing=null,csrf;
const fields=['name','email','department','title'];
async function api(path,options={}){
 const response=await fetch(path,{...options,headers:{'Content-Type':'application/json',...(csrf?{[csrf.headerName]:csrf.token}:{}),...options.headers}});
 if(response.redirected){location.href='/login';throw Error('Session expired');}
 if(!response.ok)throw Error('Request failed ('+response.status+'). Check input or duplicate email.');
 return response.status===204?null:response.json();
}
function reset(){editing=null;$('employeeForm').reset();$('formTitle').textContent='Add employee';}
function render(){
 $('total').textContent=employees.length;$('departments').textContent=new Set(employees.map(e=>e.department.toLowerCase())).size;
 const q=$('search').value.toLowerCase();$('rows').replaceChildren();
 for(const e of employees.filter(e=>fields.some(f=>e[f].toLowerCase().includes(q)))){
 const tr=document.createElement('tr');for(const f of fields){const td=document.createElement('td');td.textContent=e[f];tr.append(td);}
 const actions=document.createElement('td');const edit=document.createElement('button');edit.textContent='Edit';edit.onclick=()=>{editing=e.id;for(const f of fields)$(f).value=e[f];$('formTitle').textContent='Edit employee';};
 const del=document.createElement('button');del.textContent='Delete';del.className='secondary';del.onclick=async()=>{if(!confirm('Delete this employee?'))return;try{await api('/api/employees/'+e.id,{method:'DELETE'});if(editing===e.id)reset();await load();}catch(err){$('status').textContent=err.message;}};
 actions.append(edit,del);tr.append(actions);$('rows').append(tr);
 }
}
async function load(){employees=await api('/api/employees');render();}
$('search').oninput=render;$('cancel').onclick=reset;
$('employeeForm').onsubmit=async event=>{event.preventDefault();try{const body=Object.fromEntries(fields.map(f=>[f,$(f).value]));await api('/api/employees'+(editing?'/'+editing:''),{method:editing?'PUT':'POST',body:JSON.stringify(body)});reset();await load();$('status').textContent='Employee saved.';}catch(err){$('status').textContent=err.message;}};
$('logout').onclick=()=>{if(!csrf)return;const form=document.createElement('form');form.method='POST';form.action='/logout';const token=document.createElement('input');token.type='hidden';token.name=csrf.parameterName;token.value=csrf.token;form.append(token);document.body.append(form);form.submit();};
(async()=>{try{csrf=await api('/api/csrf');await load();}catch(err){$('status').textContent=err.message;}})();