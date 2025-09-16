function Checkuser() {
    var id = document.getElementById('username')
    var name = id.value
    var check1 = /^[\w-]{4,16}$/.test(name)
    var checkuser = document.getElementById('check1')
    if (name === '' || check1 === false) {
        // alert('不能为空')
        checkuser.innerText = '格式错误'
        checkuser.style.color = 'red'
        return false;
    }

    // alert('格式正确')
    var request = new XMLHttpRequest();
    request.onreadystatechange = function () {
        if (request.status === 200 && request.readyState === 4) {
            var responseText = request.responseText;
            var result = JSON.parse(responseText);
            var code = result.code;
            if (code === 200) {
                checkuser.innerText = result.data
                checkuser.style.color = 'green'
            } else {
                checkuser.innerText = result.data
                checkuser.style.color = 'red'
            }
        }
    }
    request.open('get', '/user/checkUserName?username=' + document.getElementById('username').value)
    request.send()

    checkuser.innerText='格式正确'
    checkuser.style.color='green'
    return true

}

function Checkpass() {
    var pass = document.getElementById('password')
    var pass = pass.value
    var checkuser = document.getElementById('check2')
    if (pass === '') {
        // alert('不能为空')
        checkuser.innerText = '不能为空'
        checkuser.style.color = 'red'
    } else {
        if (check2) {
            // alert('格式正确')
            checkuser.innerText = '格式正确'
            checkuser.style.color = 'green'
            return true
        } else {
            // alert('格式错误')
            checkuser.innerText = '格式错误'
            checkuser.style.color = 'red'
        }
    }
    return false
}

function Checkpass1() {
    var p = document.getElementById('password')
    var pass = p.value
    var p1 = document.getElementById('password1')
    var pass1 = p1.value
    var check3 = /^\S*(?=\S{6,})(?=\S*\d)(?=\S*[A-Z])(?=\S*[a-z])(?=\S*[!@#$%^&*? ])\S*$/.test(pass1)
    var checkuser = document.getElementById('check3')
    if (check3) {
        if (pass === pass1) {
            checkuser.innerText = '密码一致'
            checkuser.style.color = 'green'
            return true
        } else {
            checkuser.innerText = '密码不一致'
            checkuser.style.color = 'red'
        }
    } else {
        checkuser.innerText = '格式错误'
        checkuser.style.color = 'red'
    }
    return false
}

function loginCheck() {
    var f1 = Checkuser()
    var f2 = Checkpass()
    var f3 = Checkpass1()
    return f1 && f2 && f3
}
