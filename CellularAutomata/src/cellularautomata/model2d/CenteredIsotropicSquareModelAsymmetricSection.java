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
package cellularautomata.model2d;

import cellularautomata.Coordinates;
import cellularautomata.PartialCoordinates;
import cellularautomata.model.CenteredIsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic square region of a 2D grid with center at the origin of coordinates.
 * The asymmetric section is the one where x >= y >= 0.
 *  
 * @author Jaume
 *
 */
public interface CenteredIsotropicSquareModelAsymmetricSection extends IsotropicSquareModelAsymmetricSection, CenteredIsotropicHypercubicModelAsymmetricSection {
	
	@Override
	default Model2D wholeIsotropicModel() {
		return new CenteredIsotropicSquareModel<CenteredIsotropicSquareModelAsymmetricSection>(this);
	}

	@Override
	default int getMinX() { return 0; }

	@Override
	default int getMaxX() { return getMaxCoordinate(); }

	@Override
	default int getMinX(int y) { return y; }

	@Override
	default int getMaxX(int y) { return getMaxCoordinate(); }

	@Override
	default int getMinY() { return 0; }

	@Override
	default int getMaxY() { return getMaxCoordinate(); }

	@Override
	default int getMinY(int x) { return 0; }

	@Override
	default int getMaxY(int x) { return x; }
	
	@Override
	default int getMinCoordinate(int axis) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMinCoordinate(axis);
	}
	
	@Override
	default int getMaxCoordinate(int axis) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMaxCoordinate(axis);
	}

	@Override
	default int getMinCoordinate(int axis, PartialCoordinates coordinates) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMinCoordinate(axis, coordinates);
	}

	@Override
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMaxCoordinate(axis, coordinates);
	}
	
	@Override
	default Coordinates getMinCoordinates() {
		return new Coordinates(new int[2]);//ints are zero by default
	}
}
