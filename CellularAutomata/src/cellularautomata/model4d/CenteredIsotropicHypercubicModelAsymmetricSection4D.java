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
package cellularautomata.model4d;

import cellularautomata.Coordinates;
import cellularautomata.PartialCoordinates;
import cellularautomata.model.CenteredIsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic hypercubic region of a 4D grid with center at the origin of coordinates.
 * The asymmetric section is the one where w >= x >= y >= z >= 0.
 *  
 * @author Jaume
 *
 */
public interface CenteredIsotropicHypercubicModelAsymmetricSection4D extends IsotropicHypercubicModelAsymmetricSection4D, CenteredIsotropicHypercubicModelAsymmetricSection {

	@Override
	default Model4D wholeIsotropicModel() {
		return new CenteredIsotropicHypercubicModel4D<CenteredIsotropicHypercubicModelAsymmetricSection4D>(this);
	}
	
	@Override
	default int getMinW() { return 0; }
	
	@Override
	default int getMaxW() { return getMaxCoordinate(); }

	@Override
	default int getMinWAtX(int x) { return x; }

	@Override
	default int getMaxWAtX(int x) { return getMaxCoordinate(); }

	@Override
	default int getMinWAtY(int y) { return y; }

	@Override
	default int getMaxWAtY(int y) { return getMaxCoordinate(); }

	@Override
	default int getMinWAtZ(int z) { return z; }

	@Override
	default int getMaxWAtZ(int z) { return getMaxCoordinate(); }

	@Override
	default int getMinWAtXY(int x, int y) { return x; }

	@Override
	default int getMaxWAtXY(int x, int y) { return getMaxCoordinate(); }

	@Override
	default int getMinWAtXZ(int x, int z) { return x; }

	@Override
	default int getMaxWAtXZ(int x, int z) { return getMaxCoordinate(); }

	@Override
	default int getMinWAtYZ(int y, int z) { return y; }

	@Override
	default int getMaxWAtYZ(int y, int z) { return getMaxCoordinate(); }

	@Override
	default int getMinW(int x, int y, int z) { return x; }

	@Override
	default int getMaxW(int x, int y, int z) { return getMaxCoordinate(); }

	@Override
	default int getMinX() { return 0; }

	@Override
	default int getMaxX() { return getMaxCoordinate(); }

	@Override
	default int getMinXAtW(int w) { return 0; }

	@Override
	default int getMaxXAtW(int w) { return w; }

	@Override
	default int getMinXAtY(int y) { return y; }

	@Override
	default int getMaxXAtY(int y) { return getMaxCoordinate(); }

	@Override
	default int getMinXAtZ(int z) { return z; }

	@Override
	default int getMaxXAtZ(int z) { return getMaxCoordinate(); }

	@Override
	default int getMinXAtWY(int w, int y) { return y; }

	@Override
	default int getMaxXAtWY(int w, int y) { return w; }

	@Override
	default int getMinXAtWZ(int w, int z) { return z; }

	@Override
	default int getMaxXAtWZ(int w, int z) { return w; }

	@Override
	default int getMinXAtYZ(int y, int z) { return y; }

	@Override
	default int getMaxXAtYZ(int y, int z) { return getMaxCoordinate(); }

	@Override
	default int getMinX(int w, int y, int z) { return y; }

	@Override
	default int getMaxX(int w, int y, int z) { return w; }

	@Override
	default int getMinY() { return 0; }

	@Override
	default int getMaxY() { return getMaxCoordinate(); }

	@Override
	default int getMinYAtW(int w) { return 0; }

	@Override
	default int getMaxYAtW(int w) { return w; }

	@Override
	default int getMinYAtX(int x) { return 0; }

	@Override
	default int getMaxYAtX(int x) { return x; }

	@Override
	default int getMinYAtZ(int z) { return z; }

	@Override
	default int getMaxYAtZ(int z) { return getMaxCoordinate(); }

	@Override
	default int getMinYAtWX(int w, int x) { return 0; }

	@Override
	default int getMaxYAtWX(int w, int x) { return x; }

	@Override
	default int getMinYAtWZ(int w, int z) { return z; }

	@Override
	default int getMaxYAtWZ(int w, int z) { return w; }

	@Override
	default int getMinYAtXZ(int x, int z) { return z; }

	@Override
	default int getMaxYAtXZ(int x, int z) { return x; }

	@Override
	default int getMinY(int w, int x, int z) { return z; }

	@Override
	default int getMaxY(int w, int x, int z) { return x; }

	@Override
	default int getMinZ() { return 0; }

	@Override
	default int getMaxZ() { return getMaxCoordinate(); }

	@Override
	default int getMinZAtW(int w) { return 0; }

	@Override
	default int getMaxZAtW(int w) { return w; }

	@Override
	default int getMinZAtX(int x) { return 0; }

	@Override
	default int getMaxZAtX(int x) { return x; }

	@Override
	default int getMinZAtY(int y) { return 0; }

	@Override
	default int getMaxZAtY(int y) { return y; }

	@Override
	default int getMinZAtWX(int w, int x) { return 0; }

	@Override
	default int getMaxZAtWX(int w, int x) { return x; }

	@Override
	default int getMinZAtWY(int w, int y) { return 0; }

	@Override
	default int getMaxZAtWY(int w, int y) { return y; }

	@Override
	default int getMinZAtXY(int x, int y) { return 0; }

	@Override
	default int getMaxZAtXY(int x, int y) { return y; }

	@Override
	default int getMinZ(int w, int x, int y) { return 0; }

	@Override
	default int getMaxZ(int w, int x, int y) { return y; }
	
	@Override
	default int getMaxCoordinate(int axis) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMaxCoordinate(axis);
	}

	@Override
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMaxCoordinate(axis, coordinates);
	}
	
	@Override
	default int getMinCoordinate(int axis) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMinCoordinate(axis);
	}

	@Override
	default int getMinCoordinate(int axis, PartialCoordinates coordinates) {
		return CenteredIsotropicHypercubicModelAsymmetricSection.super.getMinCoordinate(axis, coordinates);
	}
	
	@Override
	default Coordinates getMinCoordinates() {
		return new Coordinates(new int[4]);//ints are zero by default
	}

}
