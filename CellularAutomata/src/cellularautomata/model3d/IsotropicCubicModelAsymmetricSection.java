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
package cellularautomata.model3d;

import cellularautomata.Coordinates;
import cellularautomata.PartialCoordinates;
import cellularautomata.model.IsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic square region of a 3D grid with a center position.
 * The asymmetric section is the one where x - centerX >= y - centerY >= z - centerZ >= 0.
 *  
 * @author Jaume
 *
 */
public interface IsotropicCubicModelAsymmetricSection extends Model3D, IsotropicHypercubicModelAsymmetricSection {

	@Override
	default Model3D wholeIsotropicModel() {
		return new IsotropicCubicModel<IsotropicCubicModelAsymmetricSection>(this);
	}

	@Override
	default int getMaxX() { return getMinX() + getSize() - 1; }

	@Override
	default int getMinXAtY(int y) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtY(int y) { return getMinX() + getSize() - 1; }

	@Override
	default int getMinXAtZ(int z) { return z - getMinZ() + getMinX(); }

	@Override
	default int getMaxXAtZ(int z) { return getMinX() + getSize() - 1; }

	@Override
	default int getMinX(int y, int z) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxX(int y, int z) { return getMinX() + getSize() - 1; }

	@Override
	default int getMaxY() { return getMinY() + getSize() - 1; }

	@Override
	default int getMinYAtX(int x) { return getMinY(); }

	@Override
	default int getMaxYAtX(int x) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinYAtZ(int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtZ(int z) { return getMinY() + getSize() - 1; }

	@Override
	default int getMinY(int x, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxY(int x, int z) { return x - getMinX() + getMinY(); }

	@Override
	default int getMaxZ() { return getMinZ() + getSize() - 1; }

	@Override
	default int getMinZAtX(int x) { return getMinZ(); }

	@Override
	default int getMaxZAtX(int x) { return x - getMinX() + getMinZ(); }

	@Override
	default int getMinZAtY(int y) { return getMinZ(); }

	@Override
	default int getMaxZAtY(int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMinZ(int x, int y) { return getMinZ(); }

	@Override
	default int getMaxZ(int x, int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMaxCoordinate(int axis) {
	    return IsotropicHypercubicModelAsymmetricSection.super.getMaxCoordinate(axis);
	}

	@Override
	default int getMinCoordinate(int axis, PartialCoordinates coordinates) {
	    return IsotropicHypercubicModelAsymmetricSection.super.getMinCoordinate(axis, coordinates);
	}

	@Override
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
	    return IsotropicHypercubicModelAsymmetricSection.super.getMaxCoordinate(axis, coordinates);
	}
	
	@Override
	default Coordinates getMinCoordinates() {
		return new Coordinates(new int[] {getMinX(), getMinY(), getMinZ()});
	}
	
}
