/* Aether2DImgMaker -- console app to generate images of the Aether cellular automaton in 2D
    Copyright (C) 2017-2026 Jaume Ribas

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <http://www.gnu.org/licenses/>
 */
package cellularautomata.model;

import cellularautomata.Coordinates;
import cellularautomata.Utils;

public class IsotropicHypercubicModel<AsymmetricSection_Type extends IsotropicHypercubicModelAsymmetricSection> implements Model {
	
	protected final AsymmetricSection_Type asymmetricSection;
	protected int[] centerCoordinates;
	
	public IsotropicHypercubicModel(AsymmetricSection_Type asymmetricSection) {
		this.asymmetricSection = asymmetricSection;
		centerCoordinates = asymmetricSection.getMinCoordinates().getCopyAsArray();
	}
	
	public AsymmetricSection_Type asymmetricSection() {
		return asymmetricSection;
	}

	@Override
	public int getGridDimension() {
		return asymmetricSection.getGridDimension();
	}

	@Override
	public String getAxisLabel(int axis) {
		return asymmetricSection.getAxisLabel(axis);
	}

	@Override
	public int getMinCoordinate(int axis) {
		return asymmetricSection.getMinCoordinate(axis) - asymmetricSection.getSize() + 1;
	}

	@Override
	public int getMaxCoordinate(int axis) {
		return asymmetricSection.getMaxCoordinate(axis);
	}

	@Override
	public String getSubfolderPath() {
		return asymmetricSection.getWholeIsotropicModelSubfolderPath();
	}

	@Override
	public Boolean nextStep() throws Exception {
		Boolean result = asymmetricSection.nextStep();
		centerCoordinates = asymmetricSection.getMinCoordinates().getCopyAsArray();
		return result;
	}

	@Override
	public Boolean isChanged() {
		return asymmetricSection.isChanged();
	}

	@Override
	public long getStep() {
		return asymmetricSection.getStep();
	}

	@Override
	public String getName() {
		return asymmetricSection.getName();
	}

	@Override
	public void backUp(String backupPath, String backupName) throws Exception {
		asymmetricSection.backUp(backupPath, backupName);
	}
	
	public Coordinates getCenterCoordinates() {
		return asymmetricSection.getMinCoordinates();
	}
	
	protected Coordinates getAsymmetricSectionCoordinates(Coordinates coordinates) {
		int[] coordsArray = coordinates.getCopyAsArray();
		int coordsLength = coordsArray.length;
		Utils.subtractFromArray(coordsArray, centerCoordinates, coordsLength);
		Utils.abs(coordsArray);
		Utils.sortDescending(coordsArray);
		Utils.addToArray(coordsArray, centerCoordinates, coordsLength);
		return new Coordinates(coordsArray);
	}
}
