package es.iesjandula.jugador.models;

public class Jugador
{
	private int dorsal;
	private String nombre;
	private int goles;
	private int tarjetas;
	
	public Jugador()
	{
		
	}

	/**
	 * @return the dorsal
	 */
	public int getDorsal()
	{
		return dorsal;
	}

	/**
	 * @param dorsal the dorsal to set
	 */
	public void setDorsal(int dorsal)
	{
		this.dorsal = dorsal;
	}

	/**
	 * @return the nombre
	 */
	public String getNombre()
	{
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre)
	{
		this.nombre = nombre;
	}

	/**
	 * @return the goles
	 */
	public int getGoles()
	{
		return goles;
	}

	/**
	 * @param goles the goles to set
	 */
	public void setGoles(int goles)
	{
		this.goles = goles;
	}

	/**
	 * @return the tarjetas
	 */
	public int getTarjetas()
	{
		return tarjetas;
	}

	/**
	 * @param tarjetas the tarjetas to set
	 */
	public void setTarjetas(int tarjetas)
	{
		this.tarjetas = tarjetas;
	}
	
	@Override
	public boolean equals(Object object)
	{
		if(this == object)
		{
			return true;
		}
		else if (object == null)
		{
			 return false;
		}
		else if (!(object instanceof Jugador)) 
		{
			return false;
		}
		
		Jugador jugador = (Jugador) object;
		
		return this.dorsal == jugador.dorsal;
	}
}
