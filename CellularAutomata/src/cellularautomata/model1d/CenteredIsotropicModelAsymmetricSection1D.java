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
package cellularautomata.model1d;

import cellularautomata.Coordinates;
import cellularautomata.PartialCoordinates;
import cellularautomata.model.CenteredIsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic region of a 1D grid with center at the origin of coordinates.
 * The asymmetric section is the one where x >= 0.
 *  
 * @author Jaume
 *
 */
public interface CenteredIsotropicModelAsymmetricSection1D extends IsotropicModelAsymmetricSection1D, CenteredIsotropicHypercubicModelAsymmetricSection {
	
	@Override
	default Model1D wholeIsotropicModel() {
		return new CenteredIsotropicModel1D<CenteredIsotropicModelAsymmetricSection1D>(this);
	}

	@Override
	default int getMinX() { return 0; }

	@Override
	default int getMaxX() { return getMaxCoordinate(); }
	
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
		return 0;
	}

	@Override
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
		return getMaxCoordinate();
	}
	
	@Override
	default Coordinates getMinCoordinates() {
		return new Coordinates(new int[1]);//ints are zero by default
	}

}
