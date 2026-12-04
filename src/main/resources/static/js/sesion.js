const API_URL = '/api/v1/usuarios';

const formLogin = document.getElementById('formLogin');
const panelSesion = document.getElementById('panelSesion');
const footerLogin = document.getElementById('footerLogin');
const alerta = document.getElementById('alerta');
const btnLogout = document.getElementById('btnLogout');

function mostrarAlerta(mensaje, tipo) {
    alerta.textContent = mensaje;
    alerta.className = 'alerta ' + tipo;
}

function mostrarPerfil(usuario) {
    formLogin.classList.add('oculto');
    footerLogin.classList.add('oculto');
    panelSesion.classList.remove('oculto');
    const apellido2 = usuario.apellido2 ? ' ' + usuario.apellido2 : '';
    document.getElementById('userNombre').textContent = usuario.nombre + ' ' + usuario.apellido1 + apellido2;
    document.getElementById('userCorreo').textContent = usuario.correo;
    document.getElementById('userIniciales').textContent = (usuario.nombre[0] + usuario.apellido1[0]).toUpperCase();
    document.getElementById('userEdad').textContent = usuario.edad + ' años';
    document.getElementById('userPeso').textContent = usuario.peso + ' kg';
    document.getElementById('userAltura').textContent = usuario.altura + ' m';
    document.getElementById('userId').textContent = usuario.id;
    const imc = (usuario.peso / (usuario.altura * usuario.altura)).toFixed(1);
    document.getElementById('userImc').textContent = imc;
}

const usuarioGuardado = localStorage.getItem('fitapp_usuario');
if (usuarioGuardado) {
    mostrarPerfil(JSON.parse(usuarioGuardado));
}

formLogin.addEventListener('submit', async (e) => {
    e.preventDefault();
    alerta.classList.add('oculto');
    const texto = document.getElementById('identificador').value.trim().toLowerCase();
    try {
        const respuesta = await fetch(API_URL);
        if (!respuesta.ok) {
            mostrarAlerta('Error al conectar con el servidor.', 'error');
            return;
        }
        const usuarios = await respuesta.json();
        const encontrado = usuarios.find(u => u.correo.toLowerCase() === texto || u.id.toLowerCase() === texto);
        if (!encontrado) {
            mostrarAlerta('No se encontró ningún usuario con ese correo o ID.', 'error');
            return;
        }
        localStorage.setItem('fitapp_usuario', JSON.stringify(encontrado));
        mostrarPerfil(encontrado);
    } catch (error) {
        mostrarAlerta('No hay conexión con el servidor.', 'error');
    }
});

btnLogout.addEventListener('click', () => {
    localStorage.removeItem('fitapp_usuario');
    panelSesion.classList.add('oculto');
    formLogin.classList.remove('oculto');
    footerLogin.classList.remove('oculto');
    formLogin.reset();
    alerta.classList.add('oculto');
});