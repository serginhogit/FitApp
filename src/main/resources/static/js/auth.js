const API_URL = window.location.origin.includes('localhost:8080') ? '/api/v1/usuarios' : 'http://localhost:8080/api/v1/usuarios';

const STORAGE_KEY = 'fitapp_usuario';

function mostrarAlerta(mensaje, tipo = 'error') {
    const alerta = document.getElementById('alerta');
    if (!alerta) return;
    alerta.textContent = mensaje;
    alerta.className = `alerta ${tipo}`;
}

function ocultarAlerta() {
    const alerta = document.getElementById('alerta');
    if (!alerta) return;
    alerta.className = 'alerta oculto';
}

function inicializarLogin() {
    const formLogin = document.getElementById('formLogin');
    if (!formLogin) return;

    const panelSesion = document.getElementById('panelSesion');
    const footerLogin = document.getElementById('footerLogin');
    const btnSubmit = document.getElementById('btnSubmit');
    const btnLogout = document.getElementById('btnLogout');

    function renderizarSesion(usuario) {
        formLogin.classList.add('oculto');
        footerLogin.classList.add('oculto');
        panelSesion.classList.remove('oculto');
        const apellidos = [usuario.apellido1, usuario.apellido2].filter(Boolean).join(' ');
        document.getElementById('userNombre').textContent = `${usuario.nombre} ${apellidos}`;
        document.getElementById('userCorreo').textContent = usuario.correo;
        const iniciales = `${usuario.nombre?.[0] || ''}${usuario.apellido1?.[0] || ''}`.toUpperCase();
        document.getElementById('userIniciales').textContent = iniciales;
        document.getElementById('userEdad').textContent = `${usuario.edad} años`;
        document.getElementById('userPeso').textContent = `${usuario.peso} kg`;
        document.getElementById('userAltura').textContent = `${usuario.altura} m`;
        document.getElementById('userId').textContent = usuario.id;
        const imc = usuario.altura > 0 ? (usuario.peso / (usuario.altura * usuario.altura)).toFixed(1) : '-';
        document.getElementById('userImc').textContent = imc;
    }

    const sesionGuardada = localStorage.getItem(STORAGE_KEY);
    if (sesionGuardada) {
        try {
            renderizarSesion(JSON.parse(sesionGuardada));
        } catch {
            localStorage.removeItem(STORAGE_KEY);
        }
    }

    formLogin.addEventListener('submit', async (e) => {
        e.preventDefault();
        ocultarAlerta();
        const identificador = document.getElementById('identificador').value.trim().toLowerCase();
        if (!identificador) return;
        btnSubmit.disabled = true;
        btnSubmit.textContent = 'Comprobando...';
        try {
            const respuesta = await fetch(API_URL);
            if (!respuesta.ok) {
                throw new Error(`Error del servidor (${respuesta.status})`);
            }
            const usuarios = await respuesta.json();
            const encontrado = usuarios.find((u) => u.correo.toLowerCase() === identificador || u.id.toLowerCase() === identificador);
            if (!encontrado) {
                mostrarAlerta('No existe ningún usuario con ese correo o ID.');
                return;
            }
            localStorage.setItem(STORAGE_KEY, JSON.stringify(encontrado));
            renderizarSesion(encontrado);
        } catch {
            mostrarAlerta('No se pudo conectar con el servidor en http://localhost:8080.');
        } finally {
            btnSubmit.disabled = false;
            btnSubmit.textContent = 'Iniciar sesión';
        }
    });

    btnLogout.addEventListener('click', () => {
        localStorage.removeItem(STORAGE_KEY);
        panelSesion.classList.add('oculto');
        formLogin.classList.remove('oculto');
        footerLogin.classList.remove('oculto');
        formLogin.reset();
        ocultarAlerta();
    });
}

function inicializarRegistro() {
    const formRegistro = document.getElementById('formRegistro');
    if (!formRegistro) return;
    const btnSubmit = document.getElementById('btnSubmit');
    formRegistro.addEventListener('submit', async (e) => {
        e.preventDefault();
        ocultarAlerta();
        const apellido2Valor = document.getElementById('apellido2').value.trim();
        const nuevoUsuario = {
            correo: document.getElementById('correo').value.trim(),
            nombre: document.getElementById('nombre').value.trim(),
            apellido1: document.getElementById('apellido1').value.trim(),
            apellido2: apellido2Valor.length > 0 ? apellido2Valor : null,
            edad: parseInt(document.getElementById('edad').value, 10),
            peso: parseFloat(document.getElementById('peso').value),
            altura: parseFloat(document.getElementById('altura').value)
        };
        btnSubmit.disabled = true;
        btnSubmit.textContent = 'Registrando...';

        try {
            const respuesta = await fetch(API_URL, {
                method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(nuevoUsuario)
            });
            if (!respuesta.ok) {
                const datosError = await respuesta.json().catch(() => null);
                const mensajeError = datosError?.message || datosError?.error || `Error ${respuesta.status}`;
                throw new Error(mensajeError);
            }
            const usuarioCreado = await respuesta.json();
            localStorage.setItem(STORAGE_KEY, JSON.stringify(usuarioCreado));
            mostrarAlerta('Cuenta creada correctamente. Redirigiendo a tu perfil...', 'ok');
            setTimeout(() => {
                window.location.href = 'login.html';
            }, 900);
        } catch (err) {
            const sinConexion = err.message.includes('Failed to fetch');
            mostrarAlerta(sinConexion ? 'No se pudo conectar con el servidor en http://localhost:8080.' : `No se pudo completar el registro: ${err.message}`);
        } finally {
            btnSubmit.disabled = false;
            btnSubmit.textContent = 'Crear cuenta';
        }
    });
}

document.addEventListener('DOMContentLoaded', () => {
    inicializarLogin();
    inicializarRegistro();
});