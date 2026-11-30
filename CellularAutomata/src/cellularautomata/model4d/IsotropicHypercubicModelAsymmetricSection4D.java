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
import cellularautomata.model.IsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic hypercubic region of a 4D grid with a center position.
 * The asymmetric section is the one where w - centerW >= x - centerX >= y - centerY >= z - centerZ >= 0.
 *  
 * @author Jaume
 *
 */
public interface IsotropicHypercubicModelAsymmetricSection4D extends Model4D, IsotropicHypercubicModelAsymmetricSection {

	@Override
	default Model4D wholeIsotropicModel() {
		return new IsotropicHypercubicModel4D<IsotropicHypercubicModelAsymmetricSection4D>(this);
	}
	
	@Override
	default int getMaxW() { return getMinW() + getSize() - 1; }

	@Override
	default int getMinWAtX(int x) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxWAtX(int x) { return getMinW() + getSize() - 1; }

	@Override
	default int getMinWAtY(int y) { return y - getMinY() + getMinW(); }

	@Override
	default int getMaxWAtY(int y) { return getMinW() + getSize() - 1; }

	@Override
	default int getMinWAtZ(int z) { return z - getMinZ() + getMinW(); }

	@Override
	default int getMaxWAtZ(int z) { return getMinW() + getSize() - 1; }

	@Override
	default int getMinWAtXY(int x, int y) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxWAtXY(int x, int y) { return getMinW() + getSize() - 1; }

	@Override
	default int getMinWAtXZ(int x, int z) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxWAtXZ(int x, int z) { return getMinW() + getSize() - 1; }

	@Override
	default int getMinWAtYZ(int y, int z) { return y - getMinY() + getMinW(); }

	@Override
	default int getMaxWAtYZ(int y, int z) { return getMinW() + getSize() - 1; }

	@Override
	default int getMinW(int x, int y, int z) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxW(int x, int y, int z) { return getMinW() + getSize() - 1; }

	@Override
	default int getMaxX() { return getMinX() + getSize() - 1; }

	@Override
	default int getMinXAtW(int w) { return getMinX(); }

	@Override
	default int getMaxXAtW(int w) { return w - getMinW() + getMinX(); }

	@Override
	default int getMinXAtY(int y) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtY(int y) { return getMinX() + getSize() - 1; }

	@Override
	default int getMinXAtZ(int z) { return z - getMinZ() + getMinX(); }

	@Override
	default int getMaxXAtZ(int z) { return getMinX() + getSize() - 1; }

	@Override
	default int getMinXAtWY(int w, int y) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtWY(int w, int y) { return w - getMinW() + getMinX(); }

	@Override
	default int getMinXAtWZ(int w, int z) { return z - getMinZ() + getMinX(); }

	@Override
	default int getMaxXAtWZ(int w, int z) { return w - getMinW() + getMinX(); }

	@Override
	default int getMinXAtYZ(int y, int z) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtYZ(int y, int z) { return getMinX() + getSize() - 1; }

	@Override
	default int getMinX(int w, int y, int z) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxX(int w, int y, int z) { return w - getMinW() + getMinX(); }

	@Override
	default int getMaxY() { return getMinY() + getSize() - 1; }

	@Override
	default int getMinYAtW(int w) { return getMinY(); }

	@Override
	default int getMaxYAtW(int w) { return w - getMinW() + getMinY(); }

	@Override
	default int getMinYAtX(int x) { return getMinY(); }

	@Override
	default int getMaxYAtX(int x) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinYAtZ(int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtZ(int z) { return getMinY() + getSize() - 1; }

	@Override
	default int getMinYAtWX(int w, int x) { return getMinY(); }

	@Override
	default int getMaxYAtWX(int w, int x) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinYAtWZ(int w, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtWZ(int w, int z) { return w - getMinW() + getMinY(); }

	@Override
	default int getMinYAtXZ(int x, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtXZ(int x, int z) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinY(int w, int x, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxY(int w, int x, int z) { return x - getMinX() + getMinY(); }

	@Override
	default int getMaxZ() { return getMinZ() + getSize() - 1; }

	@Override
	default int getMinZAtW(int w) { return getMinZ(); }

	@Override
	default int getMaxZAtW(int w) { return w - getMinW() + getMinZ(); }

	@Override
	default int getMinZAtX(int x) { return getMinZ(); }

	@Override
	default int getMaxZAtX(int x) { return x - getMinX() + getMinZ(); }

	@Override
	default int getMinZAtY(int y) { return getMinZ(); }

	@Override
	default int getMaxZAtY(int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMinZAtWX(int w, int x) { return getMinZ(); }

	@Override
	default int getMaxZAtWX(int w, int x) { return x - getMinX() + getMinZ(); }

	@Override
	default int getMinZAtWY(int w, int y) { return getMinZ(); }

	@Override
	default int getMaxZAtWY(int w, int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMinZAtXY(int x, int y) { return getMinZ(); }

	@Override
	default int getMaxZAtXY(int x, int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMinZ(int w, int x, int y) { return getMinZ(); }

	@Override
	default int getMaxZ(int w, int x, int y) { return y - getMinY() + getMinZ(); }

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
		return new Coordinates(new int[] {getMinW(), getMinX(), getMinY(), getMinZ()});
	}

}
