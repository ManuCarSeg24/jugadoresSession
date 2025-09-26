package es.iesjandula.jugador.rest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import es.iesjandula.jugador.models.Jugador;
import es.iesjandula.jugador.utils.MiExcepcion;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/jugadores")
public class RestControllersJugadores
{
	// ------Atributos------

	private List<Jugador> jugadores;

	// ------Constructor------

	@PostConstruct
	public void init()
	{
		this.jugadores = new ArrayList<Jugador>();
	}

	// ------POST------

	@RequestMapping(value = "/", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<?> crearJugador(@RequestBody(required = true) Jugador jugador)
	{
		try
		{
			if (this.jugadores.contains(jugador))
			{
				throw new MiExcepcion("Ya existe un jugador con el dorsal: " + jugador.getDorsal());
			}

			jugadores.add(jugador);

			return ResponseEntity.ok().build();

		} 
		catch (MiExcepcion miExcepcion)
		{
			return ResponseEntity.badRequest().body(miExcepcion.getMessage());
		}
	}

	// ------PUT------

	@RequestMapping(value = "/", method = RequestMethod.PUT, consumes = "application/json")
	public ResponseEntity<?> modificarJugador(@RequestBody(required = true) Jugador jugador)
	{
		try
		{
			int indice = this.jugadores.indexOf(jugador);

			if (indice == -1)
			{
				throw new MiExcepcion("No existe un jugador con el dorsal: " + jugador.getDorsal());
			}

			Jugador jugadorLista = this.jugadores.get(indice);

			jugadorLista.setNombre(jugador.getNombre());
			jugadorLista.setGoles(jugador.getGoles());
			jugadorLista.setTarjetas(jugador.getTarjetas());

			return ResponseEntity.ok().build();
		} 
		catch (MiExcepcion miExcepcion)
		{
			return ResponseEntity.badRequest().body(miExcepcion.getMessage());
		}
	}

	// ------DELETE------

	@RequestMapping(value = "/{dorsal}", method = RequestMethod.DELETE)
	public ResponseEntity<?> borrarJugador(@PathVariable("dorsal") int dorsal)
	{
		try
		{
			int indiceEncontrado = -1;

			int i = 0;
			while (i < this.jugadores.size() && indiceEncontrado == -1)
			{
				Jugador jugador = this.jugadores.get(i);

				if (jugador.getDorsal() == dorsal)
				{
					indiceEncontrado = i;
				}
				i++;
			}

			if (indiceEncontrado == -1)
			{
				throw new MiExcepcion("No existe un jugador con el dorsal: " + dorsal);
			}

			this.jugadores.remove(indiceEncontrado);

			return ResponseEntity.ok().build();
		} 
		catch (MiExcepcion miExcepcion)
		{
			return ResponseEntity.badRequest().body(miExcepcion.getMessage());
		}
	}

	// ------GET------

	@RequestMapping(value = "/{dorsal}", method = RequestMethod.GET)
	public ResponseEntity<?> obtenerJugador(@PathVariable("dorsal") int dorsal)
	{
		try
		{
			int indiceEncontrado = -1;

			int i = 0;
			while (i < this.jugadores.size() && indiceEncontrado == -1)
			{
				Jugador jugador = this.jugadores.get(i);

				if (jugador.getDorsal() == dorsal)
				{
					indiceEncontrado = i;
				}
				i++;
			}

			if (indiceEncontrado == -1)
			{
				throw new MiExcepcion("No existe un jugador con el dorsal: " + dorsal);
			}
			return ResponseEntity.ok(this.jugadores.get(indiceEncontrado));
		} 
		catch (MiExcepcion miExcepcion)
		{
			return ResponseEntity.badRequest().body(miExcepcion.getMessage());
		}
	}
	
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public ResponseEntity<?> listaJugadores()
	{
		return ResponseEntity.ok(this.jugadores);
	}
	
	@RequestMapping(method = RequestMethod.GET, value = "/userVisits")
	public ResponseEntity<Integer> handleRequest(HttpSession session)
	{
		Integer userVisits = (Integer) session.getAttribute("userVisits");
		
		if (userVisits == null)
		{
			userVisits = 0;
		}
		
		userVisits ++;
		
		System.out.println("User visits: " + userVisits);
		
		session.setAttribute("userVisits", userVisits);
		
		return ResponseEntity.ok().body(userVisits);
	}
	
	@RequestMapping(value = "/ordenarEnteros/{numero}", method = RequestMethod.GET)
	public ResponseEntity<List<Integer>> ordenarEnteros(HttpSession session, @PathVariable("numero") int numero)
	{
	    List<Integer> enteros = (List<Integer>) session.getAttribute("listaEnteros");
	    if (enteros == null) {
	        enteros = new ArrayList<>();
	    }

	    enteros.add(numero);

	    Collections.sort(enteros);
	    
	    session.setAttribute("listaEnteros", enteros);
	    
	    return ResponseEntity.ok(enteros);
	}
}
