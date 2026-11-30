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
import cellularautomata.PartialCoordinates;

/**
 * An asymmetric section of an isotropic hypercubic region of a grid with a center position.
 * The asymmetric section is the one within the region where x1 - centerX1 >= x2 - centerX2 >= x3 - centerX3 ... >= xN - centerXN >= 0.
 *  
 * @author Jaume
 *
 */
public interface IsotropicHypercubicModelAsymmetricSection extends Model {

	default Model wholeIsotropicModel() {
		return new IsotropicHypercubicModel<IsotropicHypercubicModelAsymmetricSection>(this);
	}
	
	@Override
	default int getMaxCoordinate(int axis) {
		return getMinCoordinate(axis) + getSize() - 1;
	}

	@Override
	default int getMinCoordinate(int axis, PartialCoordinates coordinates) {
		int coordCount = coordinates.getCount();
		for (int i = axis + 1; i < coordCount; i++) {
			Integer coord = coordinates.get(i);
			if (coord != null) {
				return coord - getMinCoordinate(i) + getMinCoordinate(axis);
			}
		}
		return getMinCoordinate(axis); 
	}

	@Override
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
		for (int i = axis - 1; i >= 0; i--) {
			Integer coord = coordinates.get(i);
			if (coord != null) {
				return coord - getMinCoordinate(i) + getMinCoordinate(axis);
			}
		}
		return getSize() + getMinCoordinate(axis) - 1;
	}
	
	//I'm not sure I like this method's name
	int getSize();
	
	default Coordinates getMinCoordinates() {
		int dimension = getGridDimension();
		int[] coordinates = new int[dimension];
		for (int axis = 0; axis != dimension; axis++) {
			coordinates[axis] = getMinCoordinate(axis);
		}
		return new Coordinates(coordinates);
	}
	
	String getWholeIsotropicModelSubfolderPath();
	
	default String getSubfolderPath() {
		return getWholeIsotropicModelSubfolderPath() + "/asymmetric_section";
	}
	
}
