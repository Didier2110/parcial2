package com.SIGPROD.app.config;

import com.SIGPROD.app.model.*;
import com.SIGPROD.app.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final RequirementRepository requirementRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DataInitializer(UserRepository userRepository,
                           ProjectRepository projectRepository,
                           TaskRepository taskRepository,
                           UserStoryRepository userStoryRepository,
                           RequirementRepository requirementRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.userStoryRepository = userStoryRepository;
        this.requirementRepository = requirementRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            log.info("Base de datos ya tiene datos. Omitiendo inicializacion.");
            return;
        }
        log.info("Inicializando datos del sistema SIGPROD - TechSoft Solutions S.A.S...");
        initUsers();
        initProjects();
        log.info("Datos iniciales creados exitosamente.");
    }

    private User makeUser(String nombre, String apellido, String correo, String pass, RoleEnum rol) {
        User u = new User();
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setCorreo(correo);
        u.setPasswordHash(pass);
        u.setRol(rol);
        u.setActivo(true);
        return u;
    }

    private void initUsers() {
        String pass = passwordEncoder.encode("admin123");
        List<User> users = Arrays.asList(
            // Administradores
            makeUser("Carlos",   "Administrador", "admin@techsoft.com",    pass, RoleEnum.ADMIN),
            
            // Product Owners
            makeUser("Ana",      "Gomez",         "po@techsoft.com",       pass, RoleEnum.PRODUCT_OWNER),
            makeUser("Sofia",    "Castro",        "sofia.castro@techsoft.com", pass, RoleEnum.PRODUCT_OWNER),
            
            // Project Managers
            makeUser("Luis",     "Martinez",      "pm@techsoft.com",       pass, RoleEnum.PROJECT_MANAGER),
            makeUser("Ricardo",  "Fernandez",     "ricardo.fernandez@techsoft.com", pass, RoleEnum.PROJECT_MANAGER),
            
            // Analistas de Negocio
            makeUser("Maria",    "Rodriguez",     "analista@techsoft.com", pass, RoleEnum.ANALYST),
            makeUser("Patricia", "Diaz",          "patricia.diaz@techsoft.com", pass, RoleEnum.ANALYST),
            
            // Arquitectos
            makeUser("Pedro",    "Lopez",         "arquitecto@techsoft.com", pass, RoleEnum.ARCHITECT),
            makeUser("Javier",   "Rojas",         "javier.rojas@techsoft.com", pass, RoleEnum.ARCHITECT),
            
            // Diseñadores UI/UX
            makeUser("Laura",    "Garcia",        "uiux@techsoft.com",     pass, RoleEnum.UI_UX_DESIGNER),
            makeUser("Valentina","Mendez",        "valentina.mendez@techsoft.com", pass, RoleEnum.UI_UX_DESIGNER),
            
            // Desarrolladores Frontend
            makeUser("Diego",    "Herrera",       "frontend@techsoft.com", pass, RoleEnum.FRONTEND_DEV),
            makeUser("Felipe",   "Torres",        "felipe.torres@techsoft.com", pass, RoleEnum.FRONTEND_DEV),
            makeUser("Camila",   "Ortiz",         "camila.ortiz@techsoft.com", pass, RoleEnum.FRONTEND_DEV),
            
            // Desarrolladores Backend
            makeUser("Sara",     "Moreno",        "backend@techsoft.com",  pass, RoleEnum.BACKEND_DEV),
            makeUser("Miguel",   "Navarro",       "miguel.navarro@techsoft.com", pass, RoleEnum.BACKEND_DEV),
            makeUser("Andrea",   "Ramirez",       "andrea.ramirez@techsoft.com", pass, RoleEnum.BACKEND_DEV),
            
            // QA Engineers
            makeUser("Andres",   "Silva",         "qa@techsoft.com",       pass, RoleEnum.QA_ENGINEER),
            makeUser("Natalia",  "Parra",         "natalia.parra@techsoft.com", pass, RoleEnum.QA_ENGINEER),
            
            // DevOps Engineers
            makeUser("Catalina", "Vargas",        "devops@techsoft.com",   pass, RoleEnum.DEVOPS_ENGINEER),
            makeUser("Daniel",   "Suarez",        "daniel.suarez@techsoft.com", pass, RoleEnum.DEVOPS_ENGINEER)
        );
        userRepository.saveAll(users);
        log.info("{} usuarios creados", users.size());
    }

    private void initProjects() {
        // Obtener usuarios
        User pm1 = userRepository.findByCorreo("pm@techsoft.com").orElseThrow();
        User pm2 = userRepository.findByCorreo("ricardo.fernandez@techsoft.com").orElseThrow();
        User po1 = userRepository.findByCorreo("po@techsoft.com").orElseThrow();
        User po2 = userRepository.findByCorreo("sofia.castro@techsoft.com").orElseThrow();
        User fe1 = userRepository.findByCorreo("frontend@techsoft.com").orElseThrow();
        User fe2 = userRepository.findByCorreo("felipe.torres@techsoft.com").orElseThrow();
        User fe3 = userRepository.findByCorreo("camila.ortiz@techsoft.com").orElseThrow();
        User be1 = userRepository.findByCorreo("backend@techsoft.com").orElseThrow();
        User be2 = userRepository.findByCorreo("miguel.navarro@techsoft.com").orElseThrow();
        User be3 = userRepository.findByCorreo("andrea.ramirez@techsoft.com").orElseThrow();
        User qa1 = userRepository.findByCorreo("qa@techsoft.com").orElseThrow();
        User qa2 = userRepository.findByCorreo("natalia.parra@techsoft.com").orElseThrow();
        User an1 = userRepository.findByCorreo("analista@techsoft.com").orElseThrow();
        User an2 = userRepository.findByCorreo("patricia.diaz@techsoft.com").orElseThrow();
        User ar1 = userRepository.findByCorreo("arquitecto@techsoft.com").orElseThrow();
        User ux1 = userRepository.findByCorreo("uiux@techsoft.com").orElseThrow();
        User do1 = userRepository.findByCorreo("devops@techsoft.com").orElseThrow();

        // ========== PROYECTO 1: E-Commerce TechMart ==========
        Project p1 = createProject("Sistema E-Commerce TechMart",
                "Plataforma de comercio electrónico B2C con gestión de inventario, pagos y envíos",
                "TechMart S.A.", LocalDate.now().minusMonths(2), LocalDate.now().plusMonths(4),
                150000000.0, "SCRUM", ProjectStatus.ACTIVO, po1, pm1,
                Arrays.asList(fe1, fe2, be1, be2, qa1, an1, ar1, ux1, do1), pm1);

        createRequirements(p1, an1, Arrays.asList(
                new String[]{"RF-001", "FUNCIONAL", "Registro de usuarios", "El sistema debe permitir registro con email, nombre y contraseña", "ALTA", "APROBADO", "USUARIOS"},
                new String[]{"RF-002", "FUNCIONAL", "Catálogo de productos", "Mostrar productos con imagen, precio, descripción y stock", "CRITICA", "APROBADO", "PROYECTOS"},
                new String[]{"RF-003", "FUNCIONAL", "Carrito de compras", "Agregar, modificar y eliminar productos del carrito", "ALTA", "APROBADO", "TAREAS"},
                new String[]{"RF-004", "FUNCIONAL", "Proceso de pago", "Integración con pasarela de pagos (PSE, tarjetas)", "CRITICA", "EN_REVISION", "TAREAS"},
                new String[]{"RNF-001", "NO_FUNCIONAL", "Rendimiento", "El sistema debe cargar en menos de 2 segundos", "ALTA", "APROBADO", "DASHBOARD"},
                new String[]{"RNF-002", "NO_FUNCIONAL", "Seguridad", "Cumplir con PCI-DSS para manejo de pagos", "CRITICA", "APROBADO", "AUDITORIA"}
        ));

        createUserStories(p1, po1, Arrays.asList(
                new String[]{"Registro de usuario", "cliente", "registrarme", "realizar compras", "MUST", "5", "8", "ACEPTADO"},
                new String[]{"Login de usuario", "cliente", "iniciar sesión", "acceder a mi cuenta", "MUST", "3", "7", "ACEPTADO"},
                new String[]{"Catálogo de productos", "comprador", "ver productos disponibles", "elegir lo que necesito", "MUST", "8", "10", "EN_DESARROLLO"},
                new String[]{"Carrito de compras", "cliente", "agregar productos al carrito", "comprarlos después", "MUST", "8", "10", "PARA_ACEPTACION"},
                new String[]{"Pasarela de pagos", "cliente", "pagar con tarjeta", "completar mi compra", "SHOULD", "13", "9", "BACKLOG"},
                new String[]{"Historial de pedidos", "cliente", "ver mis pedidos anteriores", "hacer seguimiento", "SHOULD", "5", "6", "BACKLOG"},
                new String[]{"Wishlist", "cliente", "guardar productos favoritos", "comprarlos luego", "COULD", "3", "4", "BACKLOG"}
        ));

        createTasks(p1, pm1, Arrays.asList(
                new Task[]{taskData("Diseñar API de autenticación", "Endpoints REST para login, register, refresh token", "BACKEND", be1, 8, "DONE", "ALTA")},
                new Task[]{taskData("Implementar pantalla de login", "UI responsiva con validación", "FRONTEND", fe1, 6, "DONE", "ALTA")},
                new Task[]{taskData("Pruebas E2E - Auth", "Pruebas del flujo de autenticación", "QA", qa1, 4, "DONE", "MEDIA")},
                new Task[]{taskData("Modelo de datos - Catálogo", "Esquema MongoDB para productos", "BACKEND", be1, 5, "DONE", "ALTA")},
                new Task[]{taskData("API REST - Productos", "CRUD de productos con filtros y búsqueda", "BACKEND", be2, 10, "IN_PROGRESS", "ALTA")},
                new Task[]{taskData("UI Catálogo productos", "Grid responsivo con filtros", "FRONTEND", fe2, 10, "IN_PROGRESS", "ALTA")},
                new Task[]{taskData("Diseño UI Carrito", "Mockups del carrito de compras", "DISENO", ux1, 4, "DONE", "MEDIA")},
                new Task[]{taskData("Implementar Carrito", "Lógica de carrito con LocalStorage", "FRONTEND", fe1, 8, "CODE_REVIEW", "ALTA")},
                new Task[]{taskData("API Carrito", "Endpoints para persistir carrito", "BACKEND", be1, 6, "CODE_REVIEW", "ALTA")},
                new Task[]{taskData("Pruebas Carrito", "Casos de prueba del carrito", "QA", qa1, 5, "TESTING", "MEDIA")}
        ));

        // ========== PROYECTO 2: Sistema de Gestión Hospitalaria ==========
        Project p2 = createProject("Sistema de Gestión Hospitalaria MediCare",
                "Plataforma integral para gestión de pacientes, citas, historias clínicas y facturación",
                "Hospital San José", LocalDate.now().minusMonths(3), LocalDate.now().plusMonths(8),
                250000000.0, "SCRUM", ProjectStatus.ACTIVO, po2, pm2,
                Arrays.asList(fe2, fe3, be2, be3, qa2, an2, ar1, do1), pm2);

        createRequirements(p2, an2, Arrays.asList(
                new String[]{"RF-HC-001", "FUNCIONAL", "Historia clínica electrónica", "Registro digital de antecedentes, diagnósticos y tratamientos", "CRITICA", "APROBADO", "REQUISITOS"},
                new String[]{"RF-HC-002", "FUNCIONAL", "Gestión de citas", "Agendar, modificar y cancelar citas médicas", "ALTA", "APROBADO", "TAREAS"},
                new String[]{"RF-HC-003", "FUNCIONAL", "Facturación", "Generar facturas de servicios prestados", "ALTA", "EN_REVISION", "REPORTES"},
                new String[]{"RNF-HC-001", "NO_FUNCIONAL", "Disponibilidad", "Sistema disponible 99.9% del tiempo", "CRITICA", "APROBADO", "DASHBOARD"},
                new String[]{"RNF-HC-002", "NO_FUNCIONAL", "Privacidad", "Cumplir con HIPAA y Ley 1581 de protección de datos", "CRITICA", "APROBADO", "AUDITORIA"}
        ));

        createUserStories(p2, po2, Arrays.asList(
                new String[]{"Registro de paciente", "médico", "registrar nuevo paciente", "crear su historia clínica", "MUST", "5", "9", "ACEPTADO"},
                new String[]{"Consulta historia clínica", "médico", "ver historial del paciente", "tomar decisiones informadas", "MUST", "8", "10", "EN_DESARROLLO"},
                new String[]{"Agendar cita", "paciente", "solicitar cita médica", "ser atendido", "MUST", "8", "9", "EN_SPRINT"},
                new String[]{"Recordatorio de citas", "paciente", "recibir recordatorios", "no olvidar mi cita", "SHOULD", "5", "6", "BACKLOG"},
                new String[]{"Recetas electrónicas", "médico", "generar recetas digitales", "prescribir medicamentos", "SHOULD", "8", "7", "BACKLOG"}
        ));

        createTasks(p2, pm2, Arrays.asList(
                new Task[]{taskData("Arquitectura del sistema", "Diseño C4 del sistema", "ARQUITECTURA", ar1, 12, "DONE", "CRITICA")},
                new Task[]{taskData("Modelo de datos pacientes", "Esquema para pacientes e historias", "BACKEND", be2, 8, "DONE", "ALTA")},
                new Task[]{taskData("API Gestión pacientes", "CRUD de pacientes", "BACKEND", be3, 10, "IN_PROGRESS", "ALTA")},
                new Task[]{taskData("UI Registro paciente", "Formulario de registro", "FRONTEND", fe2, 8, "IN_PROGRESS", "ALTA")},
                new Task[]{taskData("Sistema de autenticación", "Auth con roles médico/paciente/admin", "BACKEND", be2, 10, "CODE_REVIEW", "CRITICA")},
                new Task[]{taskData("Pruebas de seguridad", "Penetration testing", "QA", qa2, 12, "TODO", "CRITICA")}
        ));

        // ========== PROYECTO 3: App Bancaria Móvil ==========
        Project p3 = createProject("Aplicación Bancaria Móvil - BancoVirtual",
                "App móvil para consultas, transferencias, pagos y servicios bancarios",
                "BancoVirtual S.A.", LocalDate.now().minusMonths(1), LocalDate.now().plusMonths(6),
                180000000.0, "KANBAN", ProjectStatus.ACTIVO, po1, pm1,
                Arrays.asList(fe3, be3, qa1, qa2, an1, ar1, do1), pm1);

        createRequirements(p3, an1, Arrays.asList(
                new String[]{"RF-BK-001", "FUNCIONAL", "Consulta de saldos", "Mostrar saldos de cuentas en tiempo real", "CRITICA", "APROBADO", "DASHBOARD"},
                new String[]{"RF-BK-002", "FUNCIONAL", "Transferencias", "Realizar transferencias entre cuentas", "CRITICA", "APROBADO", "TAREAS"},
                new String[]{"RF-BK-003", "FUNCIONAL", "Pago de servicios", "Pagar facturas de servicios públicos", "ALTA", "APROBADO", "TAREAS"},
                new String[]{"RNF-BK-001", "NO_FUNCIONAL", "Seguridad", "Autenticación biométrica y 2FA", "CRITICA", "APROBADO", "AUDITORIA"},
                new String[]{"RNF-BK-002", "NO_FUNCIONAL", "Performance", "Transacciones procesadas en menos de 3 segundos", "ALTA", "EN_REVISION", "DASHBOARD"}
        ));

        createUserStories(p3, po1, Arrays.asList(
                new String[]{"Login biométrico", "usuario", "ingresar con huella", "acceder rápido y seguro", "MUST", "8", "10", "EN_DESARROLLO"},
                new String[]{"Ver saldos", "cliente", "consultar mis saldos", "conocer mi disponibilidad", "MUST", "5", "9", "ACEPTADO"},
                new String[]{"Hacer transferencia", "cliente", "transferir a otros bancos", "enviar dinero", "MUST", "13", "10", "EN_SPRINT"},
                new String[]{"Pagar servicios", "cliente", "pagar facturas", "cumplir con mis obligaciones", "SHOULD", "8", "8", "BACKLOG"}
        ));

        createTasks(p3, pm1, Arrays.asList(
                new Task[]{taskData("API Biométrica", "Integración con SDK biométrico", "BACKEND", be3, 10, "IN_PROGRESS", "CRITICA")},
                new Task[]{taskData("UI Login biométrico", "Pantalla de autenticación", "FRONTEND", fe3, 6, "IN_PROGRESS", "ALTA")},
                new Task[]{taskData("API Consulta saldos", "Endpoint de consulta", "BACKEND", be3, 5, "CODE_REVIEW", "ALTA")},
                new Task[]{taskData("Dashboard principal", "Home con resumen financiero", "FRONTEND", fe3, 12, "TODO", "ALTA")},
                new Task[]{taskData("Pruebas de seguridad", "Análisis de vulnerabilidades", "QA", qa2, 16, "TODO", "CRITICA")}
        ));

        // ========== PROYECTO 4: Sistema ERP Empresarial ==========
        Project p4 = createProject("Sistema ERP - GestiónTotal",
                "ERP completo con módulos de inventario, contabilidad, RRHH y CRM",
                "Corporación ABC", LocalDate.now().minusWeeks(2), LocalDate.now().plusMonths(10),
                350000000.0, "SCRUM", ProjectStatus.PLANIFICACION, po2, pm2,
                Arrays.asList(fe1, fe2, be1, be2, be3, qa1, qa2, an2, ar1, ux1, do1), pm2);

        createRequirements(p4, an2, Arrays.asList(
                new String[]{"RF-ERP-001", "FUNCIONAL", "Gestión de inventario", "Control de stock, entradas y salidas", "CRITICA", "EN_REVISION", "PROYECTOS"},
                new String[]{"RF-ERP-002", "FUNCIONAL", "Contabilidad", "Registro de movimientos contables", "CRITICA", "EN_REVISION", "REPORTES"},
                new String[]{"RF-ERP-003", "FUNCIONAL", "Nómina", "Cálculo de nómina y prestaciones", "ALTA", "BORRADOR", "REPORTES"},
                new String[]{"RNF-ERP-001", "NO_FUNCIONAL", "Escalabilidad", "Soportar 1000+ usuarios concurrentes", "ALTA", "BORRADOR", "DASHBOARD"}
        ));

        createUserStories(p4, po2, Arrays.asList(
                new String[]{"Dashboard ejecutivo", "gerente", "ver KPIs empresariales", "tomar decisiones", "MUST", "13", "10", "REFINADO"},
                new String[]{"Módulo de inventario", "almacenista", "registrar movimientos", "controlar stock", "MUST", "21", "9", "BACKLOG"},
                new String[]{"Reportes contables", "contador", "generar balances", "cumplir con normativa", "MUST", "13", "10", "BACKLOG"}
        ));

        createTasks(p4, pm2, Arrays.asList(
                new Task[]{taskData("Levantamiento de requisitos", "Entrevistas con stakeholders", "ANALISIS", an2, 20, "IN_PROGRESS", "CRITICA")},
                new Task[]{taskData("Arquitectura técnica", "Definir stack y estructura", "ARQUITECTURA", ar1, 16, "TODO", "CRITICA")},
                new Task[]{taskData("Diseño UI/UX", "Wireframes de módulos principales", "DISENO", ux1, 24, "TODO", "ALTA")}
        ));

        // ========== PROYECTO 5: Sistema de Logística FastDelivery ==========
        Project p5 = createProject("Sistema de Logística y Rastreo - FastDelivery",
                "Plataforma de gestión de envíos con rastreo GPS en tiempo real, optimización de rutas y notificaciones al cliente",
                "FastDelivery S.A.S.", LocalDate.now().minusWeeks(3), LocalDate.now().plusMonths(7),
                120000000.0, "KANBAN", ProjectStatus.ACTIVO, po1, pm2,
                Arrays.asList(fe1, fe3, be2, be3, qa1, an1, ux1, do1), pm2);

        createRequirements(p5, an1, Arrays.asList(
                new String[]{"RF-FL-001", "FUNCIONAL", "Rastreo en tiempo real", "Consulta del estado del envío en tiempo real mediante código de seguimiento", "CRITICA", "APROBADO", "DASHBOARD"},
                new String[]{"RF-FL-002", "FUNCIONAL", "Gestión de rutas", "Planificación y optimización automática de rutas de entrega", "ALTA", "APROBADO", "PROYECTOS"},
                new String[]{"RF-FL-003", "FUNCIONAL", "Notificaciones al cliente", "Envío de alertas SMS/email sobre cambios en el estado del paquete", "ALTA", "EN_REVISION", "TAREAS"},
                new String[]{"RF-FL-004", "FUNCIONAL", "Gestión de conductores", "Asignación de pedidos y seguimiento GPS de conductores", "ALTA", "BORRADOR", "TAREAS"},
                new String[]{"RNF-FL-001", "NO_FUNCIONAL", "Disponibilidad 24/7", "Sistema disponible 24/7 con SLA del 99.5%", "CRITICA", "APROBADO", "DASHBOARD"},
                new String[]{"RNF-FL-002", "NO_FUNCIONAL", "Escalabilidad", "Soportar hasta 10000 envíos diarios sin degradación", "ALTA", "EN_REVISION", "REPORTES"}
        ));

        createUserStories(p5, po1, Arrays.asList(
                new String[]{"Rastrear paquete", "cliente", "consultar dónde está mi paquete", "saber cuándo llegará", "MUST", "8", "10", "EN_DESARROLLO"},
                new String[]{"Crear orden de envío", "operador", "registrar nueva orden de envío", "procesarla en el sistema", "MUST", "5", "9", "EN_SPRINT"},
                new String[]{"Optimizar ruta", "coordinador", "visualizar la ruta óptima", "reducir tiempos de entrega", "MUST", "13", "9", "BACKLOG"},
                new String[]{"Notificación de entrega", "cliente", "recibir alertas de mi paquete", "estar informado en todo momento", "SHOULD", "5", "7", "BACKLOG"},
                new String[]{"Gestión de conductores", "supervisor", "asignar pedidos a conductores", "organizar las entregas eficientemente", "SHOULD", "8", "8", "BACKLOG"}
        ));

        createTasks(p5, pm2, Arrays.asList(
                new Task[]{taskData("API Rastreo GPS", "Endpoints para actualizar y consultar posición del envío en tiempo real", "BACKEND", be2, 10, "IN_PROGRESS", "CRITICA")},
                new Task[]{taskData("UI Seguimiento paquetes", "Pantalla de rastreo con mapa interactivo y línea de tiempo", "FRONTEND", fe1, 12, "IN_PROGRESS", "ALTA")},
                new Task[]{taskData("Integración notificaciones", "Configurar envío de SMS/email con proveedor externo (Twilio/SendGrid)", "BACKEND", be3, 8, "TODO", "ALTA")},
                new Task[]{taskData("Algoritmo de rutas", "Implementar optimización de rutas usando API de mapas", "BACKEND", be2, 16, "TODO", "ALTA")},
                new Task[]{taskData("Pruebas de integración", "Verificar flujo completo de rastreo de extremo a extremo", "QA", qa1, 8, "TODO", "ALTA")},
                new Task[]{taskData("Diseño UX rastreo", "Prototipo de pantalla de seguimiento y notificaciones", "DISENO", ux1, 6, "DONE", "MEDIA")}
        ));

        // ========== PROYECTO 6: Plataforma Educativa Online - EduTech Academy ==========
        Project p6 = createProject("Plataforma Educativa Online - EduTech Academy",
                "Plataforma integral de e-learning con cursos, videoconferencias, evaluaciones, foros y certificaciones",
                "EduTech Academy S.A.", LocalDate.now().minusWeeks(1), LocalDate.now().plusMonths(5),
                95000000.0, "SCRUM", ProjectStatus.ACTIVO, po2, pm1,
                Arrays.asList(fe2, fe3, be1, be3, qa1, qa2, an1, ux1, do1), pm1);

        createRequirements(p6, an1, Arrays.asList(
                new String[]{"RF-ET-001", "FUNCIONAL", "Gestión de cursos", "Crear, editar y eliminar cursos con módulos y lecciones", "CRITICA", "APROBADO", "PROYECTOS"},
                new String[]{"RF-ET-002", "FUNCIONAL", "Videoconferencias en directo", "Clases en vivo con hasta 500 participantes, grabación automática", "CRITICA", "APROBADO", "TAREAS"},
                new String[]{"RF-ET-003", "FUNCIONAL", "Evaluaciones y quiz", "Sistema de pruebas con preguntas variadas y calificación automática", "ALTA", "APROBADO", "TAREAS"},
                new String[]{"RF-ET-004", "FUNCIONAL", "Foros de discusión", "Espacios de debate entre estudiantes y instructores por tema", "ALTA", "EN_REVISION", "USUARIOS"},
                new String[]{"RF-ET-005", "FUNCIONAL", "Certificaciones", "Generación de certificados digitales verificables al completar cursos", "ALTA", "BORRADOR", "REPORTES"},
                new String[]{"RNF-ET-001", "NO_FUNCIONAL", "Streaming de video", "Soporte para transmisión de video HD y 4K sin lag", "CRITICA", "APROBADO", "DASHBOARD"},
                new String[]{"RNF-ET-002", "NO_FUNCIONAL", "Accesibilidad", "Cumplir con WCAG 2.1 Level AA para usuarios con discapacidades", "ALTA", "APROBADO", "AUDITORIA"}
        ));

        createUserStories(p6, po2, Arrays.asList(
                new String[]{"Crear curso", "instructor", "cargar nuevo curso con lecciones", "enseñar a mis estudiantes", "MUST", "13", "10", "EN_DESARROLLO"},
                new String[]{"Ver mis cursos", "estudiante", "consultar los cursos en los que estoy inscrito", "acceder a mis clases", "MUST", "5", "9", "ACEPTADO"},
                new String[]{"Clase en directo", "instructor", "iniciar una sesión de videoconferencia", "enseñar en vivo", "MUST", "10", "10", "EN_SPRINT"},
                new String[]{"Hacer quiz", "estudiante", "responder evaluaciones", "comprobar mi conocimiento", "MUST", "8", "9", "EN_SPRINT"},
                new String[]{"Ver calificaciones", "estudiante", "consultar mis notas", "monitorear mi progreso", "SHOULD", "5", "7", "BACKLOG"},
                new String[]{"Descargar certificado", "estudiante", "obtener certificado al completar curso", "acreditar mi aprendizaje", "SHOULD", "5", "8", "BACKLOG"}
        ));

        createTasks(p6, pm1, Arrays.asList(
                new Task[]{taskData("Modelo de datos cursos", "Estructura MongoDB para cursos, módulos, lecciones", "BACKEND", be1, 8, "DONE", "ALTA")},
                new Task[]{taskData("API Gestión cursos", "CRUD de cursos y módulos con validaciones", "BACKEND", be3, 12, "IN_PROGRESS", "ALTA")},
                new Task[]{taskData("Integración Jitsi Meet", "Integrar librería Jitsi para videoconferencias", "BACKEND", be3, 10, "IN_PROGRESS", "CRITICA")},
                new Task[]{taskData("UI Classroom", "Interfaz del aula virtual con video, chat y contenido", "FRONTEND", fe2, 16, "IN_PROGRESS", "CRITICA")},
                new Task[]{taskData("Sistema de evaluaciones", "Lógica de quiz, preguntas, calificación automática", "BACKEND", be1, 14, "CODE_REVIEW", "ALTA")},
                new Task[]{taskData("UI Quiz/Evaluaciones", "Interfaz para responder pruebas y ver resultados", "FRONTEND", fe3, 10, "CODE_REVIEW", "ALTA")},
                new Task[]{taskData("Generador de certificados", "Crear PDF de certificados digitales con firma electrónica", "BACKEND", be3, 8, "TODO", "MEDIA")},
                new Task[]{taskData("Foro de discusión", "Sistema de hilos, comentarios y notificaciones", "BACKEND", be1, 12, "TODO", "MEDIA")},
                new Task[]{taskData("UI Foros", "Interfaz para crear temas y participar en discusiones", "FRONTEND", fe2, 10, "TODO", "MEDIA")},
                new Task[]{taskData("Pruebas de carga", "Verificar performance con 1000 usuarios concurrentes", "QA", qa2, 12, "TODO", "ALTA")}
        ));

        log.info("6 proyectos demo creados con historias, tareas y requisitos asociados");
    }

    private Project createProject(String nombre, String descripcion, String cliente, 
                                  LocalDate inicio, LocalDate fin, Double presupuesto,
                                  String metodologia, ProjectStatus estado, 
                                  User po, User pm, List<User> miembros, User creador) {
        Project p = new Project();
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setCliente(cliente);
        p.setFechaInicio(inicio);
        p.setFechaFin(fin);
        p.setPresupuesto(presupuesto);
        p.setMetodologia(metodologia);
        p.setEstado(estado);
        p.setProductOwnerId(po.getId());
        p.setProjectManagerId(pm.getId());
        p.setMiembrosIds(miembros.stream().map(User::getId).toList());
        p.setCreadoPorId(creador.getId());
        return projectRepository.save(p);
    }

    private void createRequirements(Project p, User analista, List<String[]> reqData) {
        for (String[] data : reqData) {
            Requirement r = new Requirement();
            r.setProyectoId(p.getId());
            r.setCodigo(data[0]);
            r.setTipo(RequirementType.valueOf(data[1]));
            r.setNombre(data[2]);
            r.setDescripcion(data[3]);
            r.setPrioridad(Priority.valueOf(data[4]));
            r.setEstado(RequirementStatus.valueOf(data[5]));
            if (data.length > 6 && data[6] != null && !data[6].isEmpty()) {
                r.setModulo(ModuloSistema.valueOf(data[6]));
            }
            r.setVersion(1);
            r.setAnalistaId(analista.getId());
            r.setCreadoPorId(analista.getId());
            requirementRepository.save(r);
        }
    }

    private void createUserStories(Project p, User po, List<String[]> storyData) {
        for (String[] data : storyData) {
            UserStory s = new UserStory();
            s.setProyectoId(p.getId());
            s.setTitulo(data[0]);
            s.setComoRol(data[1]);
            s.setQuiero(data[2]);
            s.setPara(data[3]);
            s.setPrioridadMoscow(MoscowPriority.valueOf(data[4]));
            s.setEstimacionPuntos(Integer.parseInt(data[5]));
            s.setValorNegocio(Integer.parseInt(data[6]));
            s.setEstado(UserStoryStatus.valueOf(data[7]));
            s.setCreadoPorId(po.getId());
            userStoryRepository.save(s);
        }
    }

    private void createTasks(Project p, User pm, List<Task[]> tasksData) {
        for (Task[] tasks : tasksData) {
            for (Task t : tasks) {
                t.setProyectoId(p.getId());
                t.setCreadoPorId(pm.getId());
                taskRepository.save(t);
            }
        }
    }

    private Task taskData(String titulo, String desc, String tipo, User asignado, 
                          int horas, String estado, String prioridad) {
        Task t = new Task();
        t.setTitulo(titulo);
        t.setDescripcion(desc);
        t.setTipo(TaskType.valueOf(tipo));
        t.setAsignadoAId(asignado.getId());
        t.setAsignadoANombre(asignado.getNombreCompleto());
        t.setHorasEstimadas(horas);
        t.setEstado(TaskStatus.valueOf(estado));
        t.setPrioridad(Priority.valueOf(prioridad));
        return t;
    }
}
