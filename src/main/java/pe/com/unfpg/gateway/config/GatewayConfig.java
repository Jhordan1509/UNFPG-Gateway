package pe.com.unfpg.gateway.config;

import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.setPath;
import static org.springframework.web.servlet.function.RequestPredicates.path;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class GatewayConfig {

	// creamos una funcion para configurar las rutas
	@Bean
	public RouterFunction<ServerResponse> rutaGateway(){
		//apunta al servicio directamente
		return
		// distrito
		route("catalogo-distrito").route(path("/api/catalogo/distrito"), http()).before(uri("http://localhost:9091"))
				
				// @RequestMapping("/api/distrito")
				.before(setPath("/unfpg/api/distrito")).build()
				.and(route("catalogo-distrito-path").route(path("/api/catalogo/distrito/{segment}"), http())
						.before(uri("http://localhost:9091")).before(setPath("/unfpg/api/distrito/{segment}")).build())
				
				
				
				//areaempleo
				.and(
					route("catalogo-areaempleo")
					.route(path("/api/catalogo/areaempleo"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/areaempleo"))
					.build()
						)
				.and(
					route("catalogo-areaempleo-path")
					.route(path("/api/catalogo/areaempleo/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/areaempleo/{segment}"))
					.build()
						)
					
				

				//bloque
				.and(
					route("catalogo-bloque")
					.route(path("/api/catalogo/bloque"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/bloque"))
					.build()
						)
				.and(
					route("catalogo-bloque-path")
					.route(path("/api/catalogo/bloque/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/bloque/{segment}"))
					.build()
						)
				

				//cargo
				.and(
					route("catalogo-cargo")
					.route(path("/api/catalogo/cargo"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/cargo"))
					.build()
						)
				.and(
					route("catalogo-cargo-path")
					.route(path("/api/catalogo/cargo/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/cargo/{segment}"))
					.build()
						)
				
				//categorialibro
				.and(
					route("catalogo-categorialibro")
					.route(path("/api/catalogo/categorialibro"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/categorialibro"))
					.build()
						)
				.and(
					route("catalogo-categorialibro-path")
					.route(path("/api/catalogo/categorialibro/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/categorialibro/{segment}"))
					.build()
						)
				
				
				//conceptopago
				.and(
					route("catalogo-conceptopago")
					.route(path("/api/catalogo/conceptopago"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/conceptopago"))
					.build()
						)
				.and(
					route("catalogo-conceptopago-path")
					.route(path("/api/catalogo/conceptopago/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/conceptopago/{segment}"))
					.build()
						)
				
				
				//diasemana
				.and(
					route("catalogo-diasemana")
					.route(path("/api/catalogo/diasemana"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/diasemana"))
					.build()
						)
				.and(
					route("catalogo-diasemana-path")
					.route(path("/api/catalogo/diasemana/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/diasemana/{segment}"))
					.build()
						)
				
				//editorial
				.and(
					route("catalogo-editorial")
					.route(path("/api/catalogo/editorial"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/editorial"))
					.build()
						)
				.and(
					route("catalogo-editorial-path")
					.route(path("/api/catalogo/editorial/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/editorial/{segment}"))
					.build()
						)
				

				//estadoaula
				.and(
					route("catalogo-estadoaula")
					.route(path("/api/catalogo/estadoaula"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadoaula"))
					.build()
						)
				.and(
					route("catalogo-estadoaula-path")
					.route(path("/api/catalogo/estadoaula/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadoaula/{segment}"))
					.build()
						)
				
				//estadocivil
				.and(
					route("catalogo-estadocivil")
					.route(path("/api/catalogo/estadocivil"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadocivil"))
					.build()
						)
				.and(
					route("catalogo-estadocivil-path")
					.route(path("/api/catalogo/estadocivil/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadocivil/{segment}"))
					.build()
						)
				
				
				
				//estadomatricula
				.and(
					route("catalogo-estadomatricula")
					.route(path("/api/catalogo/estadomatricula"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadomatricula"))
					.build()
						)
				.and(
					route("catalogo-estadomatricula-path")
					.route(path("/api/catalogo/estadomatricula/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadomatricula/{segment}"))
					.build()
						)
				
				
				//estadopago
				.and(
					route("catalogo-estadopago")
					.route(path("/api/catalogo/estadopago"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadopago"))
					.build()
						)
				.and(
					route("catalogo-estadopago-path")
					.route(path("/api/catalogo/estadopago/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadopago/{segment}"))
					.build()
						)
				
				//estadoprestamolibro
				.and(
					route("catalogo-estadoprestamolibro")
					.route(path("/api/catalogo/estadoprestamolibro"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadoprestamolibro"))
					.build()
						)
				.and(
					route("catalogo-estadoprestamolibro-path")
					.route(path("/api/catalogo/estadoprestamolibro/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/estadoprestamolibro/{segment}"))
					.build()
						)
				
				//gradoinstruccion
				.and(
					route("catalogo-gradoinstruccion")
					.route(path("/api/catalogo/gradoinstruccion"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/gradoinstruccion"))
					.build()
						)
				.and(
					route("catalogo-gradoinstruccion-path")
					.route(path("/api/catalogo/gradoinstruccion/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/gradoinstruccion/{segment}"))
					.build()
						)

				//metodopago
				.and(
					route("catalogo-metodopago")
					.route(path("/api/catalogo/metodopago"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/metodopago"))
					.build()
						)
				.and(
					route("catalogo-metodopago-path")
					.route(path("/api/catalogo/metodopago/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/metodopago/{segment}"))
					.build()
						)
				

				//rol
				.and(
					route("catalogo-rol")
					.route(path("/api/catalogo/rol"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/rol"))
					.build()
						)
				.and(
					route("catalogo-rol-path")
					.route(path("/api/catalogo/rol/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/rol/{segment}"))
					.build()
						)
				

				//rollms
				.and(
					route("catalogo-rollms")
					.route(path("/api/catalogo/rollms"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/rollms"))
					.build()
						)
				.and(
					route("catalogo-rollms-path")
					.route(path("/api/catalogo/rollms/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/rollms/{segment}"))
					.build()
						)
				

				//sexo
				.and(
					route("catalogo-sexo")
					.route(path("/api/catalogo/sexo"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/sexo"))
					.build()
						)
				.and(
					route("catalogo-sexo-path")
					.route(path("/api/catalogo/sexo/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/sexo/{segment}"))
					.build()
						)
				
				
				//tipoaula
				.and(
					route("catalogo-tipoaula")
					.route(path("/api/catalogo/tipoaula"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipoaula"))
					.build()
						)
				.and(
					route("catalogo-tipoaula-path")
					.route(path("/api/catalogo/tipoaula/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipoaula/{segment}"))
					.build()
						)
				
				
				//tipocalificacion
				.and(
					route("catalogo-tipocalificacion")
					.route(path("/api/catalogo/tipocalificacion"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipocalificacion"))
					.build()
						)
				.and(
					route("catalogo-tipocalificacion-path")
					.route(path("/api/catalogo/tipocalificacion/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipocalificacion/{segment}"))
					.build()
						)
				
				
				

				//tipodocumento
				.and(
					route("catalogo-tipodocumento")
					.route(path("/api/catalogo/tipodocumento"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipodocumento"))
					.build()
						)
				.and(
					route("catalogo-tipodocumento-path")
					.route(path("/api/catalogo/tipodocumento/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipodocumento/{segment}"))
					.build()
						)
				

				
				//tipomatricula
				.and(
					route("catalogo-tipomatricula")
					.route(path("/api/catalogo/tipomatricula"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipomatricula"))
					.build()
						)
				.and(
					route("catalogo-tipomatricula-path")
					.route(path("/api/catalogo/tipomatricula/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/tipomatricula/{segment}"))
					.build()
						)

				
				

				//ubicacion
				.and(
					route("catalogo-ubicacion")
					.route(path("/api/catalogo/ubicacion"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/ubicacion"))
					.build()
						)
				.and(
					route("catalogo-ubicacion-path")
					.route(path("/api/catalogo/ubicacion/{segment}"), http())
					.before(uri("http://localhost:9091"))
					.before(setPath("/unfpg/api/ubicacion/{segment}"))
					.build()
						)

				// MICROSERVICIO PERSONA
				

				//alumno
				.and(
					route("persona-alumno")
					.route(path("/api/persona/alumno"), http())
					.before(uri("http://localhost:9092"))
					.before(setPath("/unfpg/api/alumno"))
					.build()
						)
				.and(
					route("persona-alumno-path")
					.route(path("/api/persona/alumno/{segment}"), http())
					.before(uri("http://localhost:9092"))
					.before(setPath("/unfpg/api/alumno/{segment}"))
					.build()
						)
				
				//docente
				.and(
					route("persona-docente")
					.route(path("/api/persona/docente"), http())
					.before(uri("http://localhost:9092"))
					.before(setPath("/unfpg/api/docente"))
					.build()
						)
				.and(
					route("persona-docente-path")
					.route(path("/api/persona/docente/{segment}"), http())
					.before(uri("http://localhost:9092"))
					.before(setPath("/unfpg/api/docente/{segment}"))
					.build()
						)
				
				
				// docentegrado
				.and(route("persona-docentegrado").route(path("/api/persona/docentegrado"), http())
						.before(uri("http://localhost:9092")).before(setPath("/unfpg/api/docentegrado")).build())
				.and(route("persona-docentegrado-path").route(path("/api/persona/docentegrado/{segment}"), http())
						.before(uri("http://localhost:9092")).before(setPath("/unfpg/api/docentegrado/{segment}"))
						.build())
				.and(route("persona-docentegrado-pk").route(path("/api/persona/docentegrado/{id1}/{id2}"), http())
						.before(uri("http://localhost:9092")).before(setPath("/unfpg/api/docentegrado/{id1}/{id2}"))
						.build())

				//empleado
				.and(
					route("persona-empleado")
					.route(path("/api/persona/empleado"), http())
					.before(uri("http://localhost:9092"))
					.before(setPath("/unfpg/api/empleado"))
					.build()
						)
				.and(
					route("persona-empleado-path")
					.route(path("/api/persona/empleado/{segment}"), http())
					.before(uri("http://localhost:9092"))
					.before(setPath("/unfpg/api/empleado/{segment}"))
					.build()
						)
				// empleadogrado
				.and(route("persona-empleadogrado").route(path("/api/persona/empleadogrado"), http())
						.before(uri("http://localhost:9092")).before(setPath("/unfpg/api/empleadogrado")).build())
				.and(route("persona-empleadogrado-path").route(path("/api/persona/empleadogrado/{segment}"), http())
						.before(uri("http://localhost:9092")).before(setPath("/unfpg/api/empleadogrado/{segment}"))
						.build())
				.and(route("persona-empleadogrado-pk").route(path("/api/persona/empleadogrado/{id1}/{id2}"), http())
						.before(uri("http://localhost:9092")).before(setPath("/unfpg/api/empleadogrado/{id1}/{id2}"))
						.build())

				
				
				
				
				// MICROSERVICIO 3 IDENTIIDAD Y SEGURIDA

				// usuario
				.and(route("idenyseg-usuario").route(path("/api/idenyseg/usuario"), http())
						.before(uri("http://localhost:9093")).before(setPath("/unfpg/api/usuario")).build())
				.and(route("idenyseg-usuario-path").route(path("/api/idenyseg/usuario/{segment}"), http())
						.before(uri("http://localhost:9093")).before(setPath("/unfpg/api/usuario/{segment}")).build())

				// usuariorol
				//.and(route("idenyseg-usuariorol").route(path("/api/idenyseg/usuariorol"), http())
				//		.before(uri("http://localhost:9093")).before(setPath("/unfpg/api/usuariorol")).build())
				//.and(route("idenyseg-usuariorol-pk").route(path("/api/idenyseg/usuariorol/{id1}/{id2}"), http())
				//		.before(uri("http://localhost:9093")).before(setPath("/unfpg/api/usuariorol/{id1}/{id2}"))
				//		.build())
				
				// usuariorol

				.and(route("idenyseg-usuariorol").route(path("/api/idenyseg/usuariorol"), http())
						.before(uri("http://localhost:9093")).before(setPath("/unfpg/api/usuariorol")).build())
				.and(route("idenyseg-usuariorol-path").route(path("/api/idenyseg/usuariorol/{segment}"), http())
						.before(uri("http://localhost:9093")).before(setPath("/unfpg/api/usuariorol/{segment}"))
						.build())
				.and(route("idenyseg-usuariorol-pk").route(path("/api/idenyseg/usuariorol/{id1}/{id2}"), http())
						.before(uri("http://localhost:9093")).before(setPath("/unfpg/api/usuariorol/{id1}/{id2}"))
						.build())

				
				// MICRoSERVICIO 4
				// asistencia

				.and(route("academico-asistencia").route(path("/api/academico/asistencia"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/asistencia")).build())
				.and(route("academico-asistencia-path").route(path("/api/academico/asistencia/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/asistencia/{segment}"))
						.build())
				
				// aula
				.and(route("academico-aula").route(path("/api/academico/aula"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/aula")).build())
				.and(route("academico-aula-path").route(path("/api/academico/aula/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/aula/{segment}")).build())

				// calificacion
				.and(route("academico-calificacion").route(path("/api/academico/calificacion"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/calificacion")).build())
				.and(route("academico-calificacion-path").route(path("/api/academico/calificacion/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/calificacion/{segment}"))
						.build())

				// curso
				.and(route("academico-curso").route(path("/api/academico/curso"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/curso")).build())
				.and(route("academico-curso-path").route(path("/api/academico/curso/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/curso/{segment}")).build())

				// detallematricula
				.and(route("academico-detallematricula").route(path("/api/academico/detallematricula"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/detallematricula")).build())
				.and(route("academico-detallematricula-path")
						.route(path("/api/academico/detallematricula/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/detallematricula/{segment}"))
						.build())

				// facultad
				.and(route("academico-facultad").route(path("/api/academico/facultad"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/facultad")).build())
				.and(route("academico-facultad-path").route(path("/api/academico/facultad/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/facultad/{segment}")).build())

				// horario
				.and(route("academico-horario").route(path("/api/academico/horario"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/horario")).build())
				.and(route("academico-horario-path").route(path("/api/academico/horario/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/horario/{segment}")).build())

				// matricula
				.and(route("academico-matricula").route(path("/api/academico/matricula"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/matricula")).build())
				.and(route("academico-matricula-path").route(path("/api/academico/matricula/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/matricula/{segment}")).build())

				// periodoacademico
				.and(route("academico-periodoacademico").route(path("/api/academico/periodoacademico"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/periodoacademico")).build())
				.and(route("academico-periodoacademico-path")
						.route(path("/api/academico/periodoacademico/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/periodoacademico/{segment}"))
						.build())

				// planestudio
				.and(route("academico-planestudio").route(path("/api/academico/planestudio"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/planestudio")).build())
				.and(route("academico-planestudio-path").route(path("/api/academico/planestudio/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/planestudio/{segment}"))
						.build())

				// programa
				.and(route("academico-programa").route(path("/api/academico/programa"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/programa")).build())
				.and(route("academico-programa-path").route(path("/api/academico/programa/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/programa/{segment}")).build())

				// seccion
				.and(route("academico-seccion").route(path("/api/academico/seccion"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/seccion")).build())
				.and(route("academico-seccion-path").route(path("/api/academico/seccion/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/seccion/{segment}")).build())

				// traslado
				.and(route("academico-traslado").route(path("/api/academico/traslado"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/traslado")).build())
				.and(route("academico-traslado-path").route(path("/api/academico/traslado/{segment}"), http())
						.before(uri("http://localhost:9094")).before(setPath("/unfpg/api/traslado/{segment}")).build())
		
		//MICROSERVICIO 5 FINANZAS Y PAGOS
		
		// ordenpago
		.and(route("finanzas-ordenpago").route(path("/api/finanzas/ordenpago"), http())
				.before(uri("http://localhost:9095")).before(setPath("/unfpg/api/ordenpago")).build())
		.and(route("finanzas-ordenpago-path").route(path("/api/finanzas/ordenpago/{segment}"), http())
				.before(uri("http://localhost:9095")).before(setPath("/unfpg/api/ordenpago/{segment}")).build())

		// pago
		.and(route("finanzas-pago").route(path("/api/finanzas/pago"), http())
				.before(uri("http://localhost:9095")).before(setPath("/unfpg/api/pago")).build())
		.and(route("finanzas-pago-path").route(path("/api/finanzas/pago/{segment}"), http())
				.before(uri("http://localhost:9095")).before(setPath("/unfpg/api/pago/{segment}")).build())
		
		
		
		//MICROSERVICIO 6 BIBLIOTECA	
		// ejemplarlibro
		.and(route("biblioteca-ejemplarlibro").route(path("/api/biblioteca/ejemplarlibro"), http())
				.before(uri("http://localhost:9096")).before(setPath("/unfpg/api/ejemplarlibro")).build())
		.and(route("biblioteca-ejemplarlibro-path").route(path("/api/biblioteca/ejemplarlibro/{segment}"), http())
				.before(uri("http://localhost:9096")).before(setPath("/unfpg/api/ejemplarlibro/{segment}")).build())

		//libro
		.and(route("biblioteca-libro").route(path("/api/biblioteca/libro"), http())
				.before(uri("http://localhost:9096")).before(setPath("/unfpg/api/libro")).build())
		.and(route("biblioteca-libro-path").route(path("/api/biblioteca/libro/{segment}"), http())
				.before(uri("http://localhost:9096")).before(setPath("/unfpg/api/libro/{segment}")).build())
		
		//prestamolibro
		.and(route("biblioteca-prestamolibro").route(path("/api/biblioteca/prestamolibro"), http())
				.before(uri("http://localhost:9096")).before(setPath("/unfpg/api/prestamolibro")).build())
		.and(route("biblioteca-prestamolibro-path").route(path("/api/biblioteca/prestamolibro/{segment}"), http())
				.before(uri("http://localhost:9096")).before(setPath("/unfpg/api/prestamolibro/{segment}")).build())
		
		
		//MICROSERVICIO 7 AULA VIRTUAL
		// cursolms
				.and(route("aulav-cursolms").route(path("/api/aulav/cursolms"), http())
						.before(uri("http://localhost:9097")).before(setPath("/unfpg/api/cursolms")).build())
				.and(route("aulav-cursolms-path").route(path("/api/aulav/cursolms/{segment}"), http())
						.before(uri("http://localhost:9097")).before(setPath("/unfpg/api/cursolms/{segment}")).build())
				
				
				// evaluacionlms
				.and(route("aulav-evaluacionlms").route(path("/api/aulav/evaluacionlms"), http())
						.before(uri("http://localhost:9097")).before(setPath("/unfpg/api/evaluacionlms")).build())
				.and(route("aulav-evaluacionlms-path").route(path("/api/aulav/evaluacionlms/{segment}"), http())
						.before(uri("http://localhost:9097")).before(setPath("/unfpg/api/evaluacionlms/{segment}")).build())
		
				// matriculalms
				.and(route("aulav-matriculalms").route(path("/api/aulav/matriculalms"), http())
						.before(uri("http://localhost:9097")).before(setPath("/unfpg/api/matriculalms")).build())
				.and(route("aulav-matriculalms-path").route(path("/api/aulav/matriculalms/{segment}"), http())
						.before(uri("http://localhost:9097")).before(setPath("/unfpg/api/matriculalms/{segment}")).build());
		
		

	}
}


