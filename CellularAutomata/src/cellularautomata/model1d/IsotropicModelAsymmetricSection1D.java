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
import cellularautomata.model.IsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic region of a 1D grid with a center position.
 * The asymmetric section is the one where x >= center.
 *  
 * @author Jaume
 *
 */
public interface IsotropicModelAsymmetricSection1D extends Model1D, IsotropicHypercubicModelAsymmetricSection {
	
	@Override
	default Model1D wholeIsotropicModel() {
		return new IsotropicModel1D<IsotropicModelAsymmetricSection1D>(this);
	}

	@Override
	default int getMaxX() { return getMinX() + getSize() - 1; }
	
	@Override
	default int getMaxCoordinate(int axis) {
		return getMaxX();
	}

	@Override
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
		return getMaxX();
	}

	@Override
	default int getMinCoordinate(int axis, PartialCoordinates coordinates) {
		return getMinX();
	}
	
	@Override
	default Coordinates getMinCoordinates() {
		return new Coordinates(new int[] {getMinX()});
	}


}
