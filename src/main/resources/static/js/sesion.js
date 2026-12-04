const API_URL = '/api/v1/usuarios';

const formLogin = document.getElementById('formLogin');
const alerta = document.getElementById('alerta');

function mostrarError(mensaje) {
    alerta.textContent = mensaje;
    alerta.className = 'alerta error';
}

if (localStorage.getItem('fitapp_usuario')) {
    window.location.href = '/inicio';
}

formLogin.addEventListener('submit', async (e) => {
    e.preventDefault();
    alerta.classList.add('oculto');
    const texto = document.getElementById('identificador').value.trim().toLowerCase();
    try {
        const respuesta = await fetch(API_URL);
        if (!respuesta.ok) {
            mostrarError('Error al conectar con el servidor.');
            return;
        }
        const usuarios = await respuesta.json();
        const encontrado = usuarios.find(u => u.correo.toLowerCase() === texto || u.id.toLowerCase() === texto);
        if (!encontrado) {
            mostrarError('No existe ningún usuario con ese correo o ID.');
            return;
        }
        localStorage.setItem('fitapp_usuario', JSON.stringify(encontrado));
        window.location.href = '/inicio';
    } catch (error) {
        mostrarError('No se pudo conectar con el servidor.');
    }
});