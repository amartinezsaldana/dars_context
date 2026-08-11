var loged = false;

const keyup = e => {
  if (e.keyCode == 13 && !loged) {
    login();
  }
};

window.onkeyup = keyup;

const login = () => {
  const user = document.getElementById("user").value;
  const pass = document.getElementById("pass").value;
  if (
    md5(pass) == "037b3d17ce57a276cf2eeb3578520e8c" &&
    md5(user) == "abaf876203f89a5a36427eac85da0d37"
  ) {
    document.getElementById("dep-config").style.visibility = "visible";
    document.getElementById("dep-login").style.visibility = "hidden";
    loged = true;
  } else {
    document.getElementById("dep-config").style.visibility = "hidden";
    document.getElementById("dep-login").style.visibility = "visible";
    alert("Usuario o contraseña incorrectos.");
    document.getElementById("user").value = "";
    document.getElementById("pass").value = "";
    document.getElementById("user").focus();
  }
};
