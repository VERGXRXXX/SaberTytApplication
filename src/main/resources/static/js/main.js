// ========================================
// SISTEMA SABER PRO - JAVASCRIPT
// ========================================

// Constantes del sistema
const PROMEDIO_NACIONAL = 146.0;

// Utilidades
const formatearPuntaje = (puntaje) => {
    return puntaje ? puntaje.toFixed(2) : '0.00';
};

const obtenerClaseClasificacion = (clasificacion) => {
    const clases = {
        'EXCELENTE': 'excelente',
        'SOBRESALIENTE': 'sobresaliente',
        'BUENO': 'bueno',
        'MEDIO': 'medio',
        'BAJO': 'bajo'
    };
    return clases[clasificacion] || 'bueno';
};

const calcularPorcentaje = (puntaje, max = 300) => {
    return (puntaje / max) * 100;
};

// ========================================
// GESTIÓN DE ESTUDIANTES
// ========================================

async function cargarEstudiantes() {
    try {
        const response = await fetch('/api/estudiantes');
        const estudiantes = await response.json();
        
        const tbody = document.getElementById('estudiantes-tbody');
        tbody.innerHTML = '';
        
        estudiantes.forEach(estudiante => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${estudiante.numeroIdentificacion}</td>
                <td>${estudiante.nombres} ${estudiante.apellidos}</td>
                <td>${estudiante.email}</td>
                <td>${estudiante.grado}</td>
                <td>${estudiante.jornada}</td>
                <td>
                    <span class="badge ${estudiante.activo ? 'badge-bueno' : 'badge-bajo'}">
                        ${estudiante.activo ? 'Activo' : 'Inactivo'}
                    </span>
                </td>
                <td>
                    <button class="btn-icon" onclick="verResultados('${estudiante.id}')" title="Ver Resultados">
                        📊
                    </button>
                    <button class="btn-icon" onclick="editarEstudiante('${estudiante.id}')" title="Editar">
                        ✏️
                    </button>
                </td>
            `;
            tbody.appendChild(tr);
        });
    } catch (error) {
        console.error('Error al cargar estudiantes:', error);
        mostrarAlerta('Error al cargar los estudiantes', 'danger');
    }
}

async function verResultados(estudianteId) {
    window.location.href = `/coordinador/resultados?estudianteId=${estudianteId}`;
}

// ========================================
// GESTIÓN DE RESULTADOS
// ========================================

async function cargarResultadosEstudiante(estudianteId) {
    try {
        const response = await fetch(`/api/resultados/estudiante/${estudianteId}`);
        const resultados = await response.json();
        
        const container = document.getElementById('resultados-container');
        container.innerHTML = '';
        
        if (resultados.length === 0) {
            container.innerHTML = `
                <div class="alert alert-info">
                    <p>Este estudiante aún no tiene resultados registrados.</p>
                </div>
            `;
            return;
        }
        
        resultados.forEach(resultado => {
            const card = crearTarjetaResultado(resultado);
            container.appendChild(card);
        });
    } catch (error) {
        console.error('Error al cargar resultados:', error);
        mostrarAlerta('Error al cargar los resultados', 'danger');
    }
}

function crearTarjetaResultado(resultado) {
    const div = document.createElement('div');
    div.className = 'content-card fade-in';
    
    div.innerHTML = `
        <div class="card-header">
            <div>
                <h3 class="card-title">Resultado - ${resultado.periodoAcademico}</h3>
                <p style="color: #6b7280; font-size: 14px;">Fecha: ${formatearFecha(resultado.fechaPrueba)}</p>
            </div>
            <div style="text-align: right;">
                <div class="stat-value" style="margin-bottom: 5px;">${formatearPuntaje(resultado.puntajeGlobal)}</div>
                <span class="badge badge-${obtenerClaseClasificacion(resultado.clasificacionDesempeno)}">
                    ${resultado.clasificacionDesempeno}
                </span>
            </div>
        </div>
        
        <!-- Competencias Genéricas -->
        <h4 style="color: var(--primary-color); margin-bottom: 15px;">📚 Competencias Genéricas</h4>
        <div class="competencias-grid">
            ${crearTarjetaCompetencia('Lectura Crítica', resultado.lecturaCritica, resultado.nivelLecturaCritica)}
            ${crearTarjetaCompetencia('Razonamiento Cuantitativo', resultado.razonamientoCuantitativo, resultado.nivelRazonamientoQuantitativo)}
            ${crearTarjetaCompetencia('Competencias Ciudadanas', resultado.competenciasCiudadanas, resultado.nivelCompetenciasCiudadanas)}
            ${crearTarjetaCompetencia('Comunicación Escrita', resultado.comunicacionEscrita, resultado.nivelComunicacionEscrita)}
            ${crearTarjetaCompetenciaIngles(resultado.nivelIngles, resultado.puntajeIngles)}
        </div>
        
        <!-- Competencias Específicas -->
        ${resultado.disenoSoftware || resultado.formulacionProyectosIngenieria || resultado.pensamientoCientifico ? `
            <h4 style="color: var(--primary-color); margin: 25px 0 15px 0;">💻 Competencias Específicas (Ing. Sistemas)</h4>
            <div class="competencias-grid">
                ${resultado.disenoSoftware ? crearTarjetaCompetencia('Diseño de Software', resultado.disenoSoftware, resultado.nivelDisenoSoftware) : ''}
                ${resultado.formulacionProyectosIngenieria ? crearTarjetaCompetencia('Formulación de Proyectos', resultado.formulacionProyectosIngenieria, resultado.nivelFormulacionProyectos) : ''}
                ${resultado.pensamientoCientifico ? crearTarjetaCompetencia('Pensamiento Científico', resultado.pensamientoCientifico, resultado.nivelPensamientoCientifico) : ''}
            </div>
        ` : ''}
        
        <!-- Beneficios -->
        <div style="margin-top: 25px;">
            <button class="btn btn-primary" onclick="verBeneficios('${resultado.id}')">
                🎁 Ver Beneficios Disponibles
            </button>
        </div>
    `;
    
    return div;
}

function crearTarjetaCompetencia(nombre, puntaje, nivel) {
    const porcentaje = calcularPorcentaje(puntaje);
    const niveles = crearIndicadorNiveles(nivel);
    
    return `
        <div class="competencia-card">
            <div class="competencia-header">
                <span class="competencia-nombre">${nombre}</span>
                <span class="competencia-puntaje">${formatearPuntaje(puntaje)}<span class="competencia-max">/300</span></span>
            </div>
            <div class="competencia-bar">
                <div class="competencia-fill" style="width: ${porcentaje}%"></div>
            </div>
            <div style="display: flex; justify-content: space-between; align-items: center;">
                <span style="font-size: 12px; color: #9ca3af;">Nivel de Desempeño:</span>
                ${niveles}
            </div>
        </div>
    `;
}

function crearTarjetaCompetenciaIngles(nivel, puntaje) {
    const porcentaje = calcularPorcentaje(puntaje);
    
    return `
        <div class="competencia-card">
            <div class="competencia-header">
                <span class="competencia-nombre">Inglés</span>
                <span class="badge badge-ingles">${nivel || 'N/A'}</span>
            </div>
            <div class="competencia-bar">
                <div class="competencia-fill" style="width: ${porcentaje}%"></div>
            </div>
            <div style="font-size: 12px; color: #9ca3af; margin-top: 8px;">
                Marco Común Europeo: A1, A2, B1, B2
            </div>
        </div>
    `;
}

function crearIndicadorNiveles(nivelActual) {
    let html = '<div class="nivel-indicator">';
    for (let i = 1; i <= 4; i++) {
        html += `<div class="nivel-dot ${i <= nivelActual ? 'active' : ''}"></div>`;
    }
    html += '</div>';
    return html;
}

async function verBeneficios(resultadoId) {
    try {
        const response = await fetch(`/api/resultados/${resultadoId}/beneficios`);
        const beneficios = await response.json();
        
        mostrarModalBeneficios(beneficios);
    } catch (error) {
        console.error('Error al cargar beneficios:', error);
        mostrarAlerta('Error al cargar los beneficios', 'danger');
    }
}

function mostrarModalBeneficios(beneficios) {
    const modal = document.createElement('div');
    modal.className = 'modal-overlay';
    modal.innerHTML = `
        <div class="modal-content">
            <div class="modal-header">
                <h3>🎓 Beneficios Disponibles</h3>
                <button class="btn-close" onclick="cerrarModal(this)">×</button>
            </div>
            <div class="modal-body">
                <div class="stat-card ${obtenerClaseClasificacion(beneficios.clasificacion)}">
                    <div class="stat-label">Puntaje Global</div>
                    <div class="stat-value">${formatearPuntaje(beneficios.puntajeGlobal)}</div>
                    <div class="stat-description">Promedio Nacional: ${PROMEDIO_NACIONAL} pts</div>
                </div>
                
                <h4 style="margin: 20px 0 15px 0;">📋 Beneficios:</h4>
                <ul class="beneficios-list">
                    ${beneficios.beneficios.map(b => `<li class="beneficio-item">${b}</li>`).join('')}
                </ul>
                
                ${beneficios.recomendaciones && beneficios.recomendaciones.length > 0 ? `
                    <div class="alert alert-info" style="margin-top: 20px;">
                        <strong>💡 Recomendaciones:</strong>
                        <ul style="margin: 10px 0 0 20px;">
                            ${beneficios.recomendaciones.map(r => `<li>${r}</li>`).join('')}
                        </ul>
                    </div>
                ` : ''}
            </div>
        </div>
    `;
    
    document.body.appendChild(modal);
}

function cerrarModal(button) {
    const modal = button.closest('.modal-overlay');
    modal.remove();
}

// ========================================
// ESTADÍSTICAS E INFORMES
// ========================================

async function cargarEstadisticas() {
    try {
        const response = await fetch('/api/resultados/estadisticas/generales');
        const stats = await response.json();
        
        actualizarEstadisticasGenerales(stats);
        actualizarGraficos(stats);
    } catch (error) {
        console.error('Error al cargar estadísticas:', error);
        mostrarAlerta('Error al cargar las estadísticas', 'danger');
    }
}

function actualizarEstadisticasGenerales(stats) {
    // Actualizar valores en las tarjetas de estadísticas
    const elementos = {
        'total-resultados': stats.totalResultados,
        'promedio-global': formatearPuntaje(stats.promedioGlobal),
        'promedio-nacional': PROMEDIO_NACIONAL,
        'diferencia-promedio': formatearPuntaje(stats.diferenciaConPromedioNacional),
        'elegibles-becas': stats.estudiantesElegiblesBecas,
        'elegibles-icetex': stats.estudiantesElegiblesCondonacionICETEX
    };
    
    Object.entries(elementos).forEach(([id, valor]) => {
        const elemento = document.getElementById(id);
        if (elemento) {
            elemento.textContent = valor;
        }
    });
    
    // Actualizar descripción de desempeño institucional
    const desempenoElemento = document.getElementById('desempeno-institucional');
    if (desempenoElemento) {
        desempenoElemento.textContent = stats.desempenoInstitucional;
    }
}

// ========================================
// UTILIDADES
// ========================================

function formatearFecha(fecha) {
    if (!fecha) return 'N/A';
    const date = new Date(fecha);
    return date.toLocaleDateString('es-CO', {
        year: 'numeric',
        month: 'long',
        day: 'numeric'
    });
}

function mostrarAlerta(mensaje, tipo = 'info') {
    const alerta = document.createElement('div');
    alerta.className = `alert alert-${tipo} fade-in`;
    alerta.textContent = mensaje;
    
    const container = document.querySelector('.main-container');
    if (container) {
        container.insertBefore(alerta, container.firstChild);
        
        setTimeout(() => {
            alerta.remove();
        }, 5000);
    }
}

// Estilos adicionales para el modal
const modalStyles = `
.modal-overlay {
    position: fixed;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background: rgba(0, 0, 0, 0.5);
    display: flex;
    align-items: center;
    justify-content: center;
    z-index: 1000;
    animation: fadeIn 0.3s ease;
}

.modal-content {
    background: white;
    border-radius: 12px;
    max-width: 600px;
    width: 90%;
    max-height: 90vh;
    overflow-y: auto;
    box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
}

.modal-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 20px 30px;
    border-bottom: 2px solid var(--light-color);
}

.modal-header h3 {
    color: var(--primary-color);
    font-size: 24px;
    margin: 0;
}

.btn-close {
    background: none;
    border: none;
    font-size: 32px;
    color: #9ca3af;
    cursor: pointer;
    line-height: 1;
}

.btn-close:hover {
    color: var(--danger-color);
}

.modal-body {
    padding: 30px;
}
`;

// Agregar estilos del modal al documento
const styleElement = document.createElement('style');
styleElement.textContent = modalStyles;
document.head.appendChild(styleElement);

// ========================================
// INICIALIZACIÓN
// ========================================

document.addEventListener('DOMContentLoaded', () => {
    console.log('Sistema Saber Pro inicializado');
    
    // Cargar datos según la página actual
    const path = window.location.pathname;
    
    if (path.includes('/estudiantes')) {
        cargarEstudiantes();
    } else if (path.includes('/informes')) {
        cargarEstadisticas();
    } else if (path.includes('/resultados')) {
        const urlParams = new URLSearchParams(window.location.search);
        const estudianteId = urlParams.get('estudianteId');
        if (estudianteId) {
            cargarResultadosEstudiante(estudianteId);
        }
    }
});