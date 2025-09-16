function Checkuser(){
    var id=document.getElementById('username')
    var name=id.value
    var check1=/^[\w-]{4,16}$/.test(name)
    var checkuser=document.getElementById('check1')
    if(name===''){
        // alert('不能为空')
        checkuser.innerText='不能为空'
        checkuser.style.color='red'
    }else{
        if(check1){
            // alert('格式正确')
            checkuser.innerText='格式正确'
            checkuser.style.color='green'
            return true
        }else{
            // alert('格式错误')
            checkuser.innerText='格式错误'
            checkuser.style.color='red'
        }
    }
    return false
}
function Checkpass(){
    var pass=document.getElementById('password')
    var pass=pass.value
    var check2=/^\S*(?=\S{6,})(?=\S*\d)(?=\S*[A-Z])(?=\S*[a-z])(?=\S*[!@#$%^&*? ])\S*$/.test(pass)
    var checkuser=document.getElementById('check2')
    if(pass===''){
        // alert('不能为空')
        checkuser.innerText='不能为空'
        checkuser.style.color='red'
    }else{
        if(check2){
            // alert('格式正确')
            checkuser.innerText='格式正确'
            checkuser.style.color='green'
            return true
        }else{
            // alert('格式错误')
            checkuser.innerText='格式错误'
            checkuser.style.color='red'
        }
    }
    return false
}
function loginCheck(){
    var f1=Checkuser();
    var f2=Checkpass();
    return f1&&f2;
}
