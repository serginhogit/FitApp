const API_URL = '/api/v1/usuarios';

const formRegistro = document.getElementById('formRegistro');
const alerta = document.getElementById('alerta');

function mostrarAlerta(mensaje, tipo) {
    alerta.textContent = mensaje;
    alerta.className = 'alerta ' + tipo;
}

formRegistro.addEventListener('submit', async (e) => {
    e.preventDefault();
    alerta.classList.add('oculto');
    const apellido2 = document.getElementById('apellido2').value.trim();
    const nuevoUsuario = {
        correo: document.getElementById('correo').value.trim(),
        nombre: document.getElementById('nombre').value.trim(),
        apellido1: document.getElementById('apellido1').value.trim(),
        apellido2: apellido2 !== '' ? apellido2 : null,
        edad: parseInt(document.getElementById('edad').value),
        peso: parseFloat(document.getElementById('peso').value),
        altura: parseFloat(document.getElementById('altura').value)
    };
    try {
        const respuesta = await fetch(API_URL, {
            method: 'POST', headers: {
                'Content-Type': 'application/json'
            }, body: JSON.stringify(nuevoUsuario)
        });
        if (!respuesta.ok) {
            const errorDatos = await respuesta.json().catch(() => null);
            const mensaje = errorDatos?.message || 'Error al registrar. Comprueba si el correo ya existe.';
            mostrarAlerta(mensaje, 'error');
            return;
        }
        const usuarioCreado = await respuesta.json();
        localStorage.setItem('fitapp_usuario', JSON.stringify(usuarioCreado));
        mostrarAlerta('Cuenta creada. Redirigiendo...', 'ok');
        setTimeout(() => {
            window.location.href = '/sesion';
        }, 1000);
    } catch (error) {
        mostrarAlerta('No se pudo conectar con el servidor.', 'error');
    }
});