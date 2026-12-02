/**
 * Classe en charge de 
 * @date 2 déc. 2026 - 16:35:53
 * @since carnet-naturaliste-java - V0.1
 * @author mrineau2026
 */
package fr.rineau.carnetnaturaliste;

import java.time.LocalDate;

/**
 * classe qui crée, modifie et affiche une fiche d'observtion
 */
public class Observation {
	//Attributs 
	private String speciesName;
	private String speciesLatinName;
	private String location;
	private int numberOfIndividuals;
	private LocalDate date;
	private String comment;
	
	/**
	 * Constructeur.
	 * @param speciesName
	 * @param speciesLatinName
	 * @param location
	 * @param numberOfIndividuals
	 * @param date
	 * @param comment
	 */
	public Observation(String speciesName, String speciesLatinName, String location, int numberOfIndividuals,
			LocalDate date, String comment) {		
		setSpeciesName(speciesName);
		setSpeciesLatinName(speciesLatinName);
		setLocation(location);
		setNumberOfIndividuals(numberOfIndividuals);
		setDate(date);
		setComment(comment);
	}

	/**
	 * Getter pour speciesName.
	 * @return the speciesName
	 */
	public String getSpeciesName() {
		return speciesName;
	}

	/**
	 * Setter pour speciesName.
	 * @param speciesName the speciesName to set
	 */
	public void setSpeciesName(String speciesName) {
		this.speciesName = speciesName;
	}

	/**
	 * Getter pour speciesLatinName.
	 * @return the speciesLatinName
	 */
	public String getSpeciesLatinName() {
		return speciesLatinName;
	}

	/**
	 * Setter pour speciesLatinName.
	 * @param speciesLatinName the speciesLatinName to set
	 */
	public void setSpeciesLatinName(String speciesLatinName) {
		this.speciesLatinName = speciesLatinName;
	}

	/**
	 * Getter pour location.
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * Setter pour location.
	 * @param location the location to set
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * Getter pour numberOfIndividuals.
	 * @return the numberOfIndividuals
	 */
	public int getNumberOfIndividuals() {
		return numberOfIndividuals;
	}

	/**
	 * Setter pour numberOfIndividuals.
	 * @param numberOfIndividuals the numberOfIndividuals to set
	 */
	public void setNumberOfIndividuals(int numberOfIndividuals) {
		this.numberOfIndividuals = numberOfIndividuals;
	}

	/**
	 * Getter pour date.
	 * @return the date
	 */
	public LocalDate getDate() {
		return date;
	}

	/**
	 * Setter pour date.
	 * @param date the date to set
	 */
	public void setDate(LocalDate date) {
		this.date = date;
	}

	/**
	 * Getter pour comment.
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Setter pour comment.
	 * @param comment the comment to set
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("############ Fiche d'observation ##########");
		builder.append("Observation [speciesName=");
		builder.append(speciesName);
		builder.append(", speciesLatinName=");
		builder.append(speciesLatinName);
		builder.append(", location=");
		builder.append(location);
		builder.append(", numberOfIndividuals=");
		builder.append(numberOfIndividuals);
		builder.append(", date=");
		builder.append(date);
		builder.append(", comment=");
		builder.append(comment);
		builder.append("]");
		return builder.toString();
	} 		
}
