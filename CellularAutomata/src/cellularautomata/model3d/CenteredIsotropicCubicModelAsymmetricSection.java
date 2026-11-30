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
import cellularautomata.model.CenteredIsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic square region of a 3D grid with center at the origin of coordinates.
 * The asymmetric section is the one where x >= y >= z >= 0.
 *  
 * @author Jaume
 *
 */
public interface CenteredIsotropicCubicModelAsymmetricSection extends IsotropicCubicModelAsymmetricSection, CenteredIsotropicHypercubicModelAsymmetricSection {

	@Override
	default Model3D wholeIsotropicModel() {
		return new CenteredIsotropicCubicModel<CenteredIsotropicCubicModelAsymmetricSection>(this);
	}

	@Override
	default int getMinX() { return 0; }

	@Override
	default int getMaxX() { return getMaxCoordinate(); }

	@Override
	default int getMinXAtY(int y) { return y; }

	@Override
	default int getMaxXAtY(int y) { return getMaxCoordinate(); }

	@Override
	default int getMinXAtZ(int z) { return z; }

	@Override
	default int getMaxXAtZ(int z) { return getMaxCoordinate(); }

	@Override
	default int getMinX(int y, int z) { return y; }

	@Override
	default int getMaxX(int y, int z) { return getMaxCoordinate(); }

	@Override
	default int getMinY() { return 0; }

	@Override
	default int getMaxY() { return getMaxCoordinate(); }

	@Override
	default int getMinYAtX(int x) { return 0; }

	@Override
	default int getMaxYAtX(int x) { return x; }

	@Override
	default int getMinYAtZ(int z) { return z; }

	@Override
	default int getMaxYAtZ(int z) { return getMaxCoordinate(); }

	@Override
	default int getMinY(int x, int z) { return z; }

	@Override
	default int getMaxY(int x, int z) { return x; }

	@Override
	default int getMinZ() { return 0; }

	@Override
	default int getMaxZ() { return getMaxCoordinate(); }

	@Override
	default int getMinZAtX(int x) { return 0; }

	@Override
	default int getMaxZAtX(int x) { return x; }

	@Override
	default int getMinZAtY(int y) { return 0; }

	@Override
	default int getMaxZAtY(int y) { return y; }

	@Override
	default int getMinZ(int x, int y) { return 0; }

	@Override
	default int getMaxZ(int x, int y) { return y; }
	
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
		return new Coordinates(new int[3]);//ints are zero by default
	}
	
}
