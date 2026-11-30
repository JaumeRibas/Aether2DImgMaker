/* Aether2DImgMaker -- console app to generate images of the Aether cellular automaton in 2D
    Copyright (C) 2017-2025 Jaume Ribas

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
 * An asymmetric section of an isotropic hypercubic region of a grid with center at the origin of coordinates.
 * The asymmetric section is the one within the region where x1 >= x2 >= x3 ... >= xN >= 0.
 *  
 * @author Jaume
 *
 */
public interface CenteredIsotropicHypercubicModelAsymmetricSection extends IsotropicHypercubicModelAsymmetricSection {
	
	default Model wholeIsotropicModel() {
		return new CenteredIsotropicHypercubicModel<CenteredIsotropicHypercubicModelAsymmetricSection>(this);
	}

	@Override
	default int getMinCoordinate(int axis) {
		return 0;
	}
	
	@Override
	default int getMaxCoordinate(int axis) {
		return getMaxCoordinate();
	}

	@Override
	default int getMinCoordinate(int axis, PartialCoordinates coordinates) {
		int coordCount = coordinates.getCount();
		for (int i = axis + 1; i < coordCount; i++) {
			Integer coord = coordinates.get(i);
			if (coord != null) {
				return coord;
			}
		}
		return 0;
	}

	@Override
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
		for (int i = axis - 1; i >= 0; i--) {
			Integer coord = coordinates.get(i);
			if (coord != null) {
				return coord;
			}
		}
		return getMaxCoordinate();
	}
	
	@Override
	default int getSize() {
		return getMaxCoordinate() + 1;
	}
	
	@Override
	default Coordinates getMinCoordinates() {
		return new Coordinates(new int[getGridDimension()]);//ints are zero by default
	}
	
	/**
	 * <p>Returns the max coordinate of the region on all axes (the shape and position of the region ensure that they are all equal).</p>
	 * 
	 * @return the max coordinate
	 */
	int getMaxCoordinate();
	
	String getWholeIsotropicModelSubfolderPath();
	
	default String getSubfolderPath() {
		return getWholeIsotropicModelSubfolderPath() + "/asymmetric_section";
	}
	
}
