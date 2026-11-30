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
package cellularautomata.model5d;

import cellularautomata.Coordinates;
import cellularautomata.PartialCoordinates;
import cellularautomata.model.IsotropicHypercubicModelAsymmetricSection;

/**
 * An asymmetric section of an isotropic hypercubic region of a 5D grid with a center position.
 * The asymmetric section is the one where v - centerV >= w - centerW >= x - centerX >= y - centerY >= z - centerZ >= 0.
 *  
 * @author Jaume
 *
 */
public interface IsotropicHypercubicModelAsymmetricSection5D extends Model5D, IsotropicHypercubicModelAsymmetricSection {
	
	@Override
	default Model5D wholeIsotropicModel() {
		return new IsotropicHypercubicModel5D<IsotropicHypercubicModelAsymmetricSection5D>(this);
	}

	@Override
	default int getMaxV() { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtW(int w) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxVAtW(int w) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtX(int x) { return x - getMinX() + getMinV(); }

	@Override
	default int getMaxVAtX(int x) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtY(int y) { return y - getMinY() + getMinV(); }

	@Override
	default int getMaxVAtY(int y) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtZ(int z) { return z - getMinZ() + getMinV(); }

	@Override
	default int getMaxVAtZ(int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtWX(int w, int x) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxVAtWX(int w, int x) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtWY(int w, int y) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxVAtWY(int w, int y) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtWZ(int w, int z) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxVAtWZ(int w, int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtXY(int x, int y) { return x - getMinX() + getMinV(); }

	@Override
	default int getMaxVAtXY(int x, int y) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtXZ(int x, int z) { return x - getMinX() + getMinV(); }

	@Override
	default int getMaxVAtXZ(int x, int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtYZ(int y, int z) { return y - getMinY() + getMinV(); }

	@Override
	default int getMaxVAtYZ(int y, int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtWXY(int w, int x, int y) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxVAtWXY(int w, int x, int y) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtWXZ(int w, int x, int z) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxVAtWXZ(int w, int x, int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtWYZ(int w, int y, int z) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxVAtWYZ(int w, int y, int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinVAtXYZ(int x, int y, int z) { return x - getMinX() + getMinV(); }

	@Override
	default int getMaxVAtXYZ(int x, int y, int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMinV(int w, int x, int y, int z) { return w - getMinW() + getMinV(); }

	@Override
	default int getMaxV(int w, int x, int y, int z) { return getMinV() + getSize() - 1; }

	@Override
	default int getMaxW() { return getMinW() + getSize() - 1; }

	@Override
	default int getMinWAtV(int v) { return getMinW(); }

	@Override
	default int getMaxWAtV(int v) { return v - getMinV() + getMinW(); }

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
	default int getMinWAtVX(int v, int x) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxWAtVX(int v, int x) { return v - getMinV() + getMinW(); }

	@Override
	default int getMinWAtVY(int v, int y) { return y - getMinY() + getMinW(); }

	@Override
	default int getMaxWAtVY(int v, int y) { return v - getMinV() + getMinW(); }

	@Override
	default int getMinWAtVZ(int v, int z) { return z - getMinZ() + getMinW(); }

	@Override
	default int getMaxWAtVZ(int v, int z) { return v - getMinV() + getMinW(); }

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
	default int getMinWAtVXY(int v, int x, int y) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxWAtVXY(int v, int x, int y) { return v - getMinV() + getMinW(); }

	@Override
	default int getMinWAtVXZ(int v, int x, int z) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxWAtVXZ(int v, int x, int z) { return v - getMinV() + getMinW(); }

	@Override
	default int getMinWAtVYZ(int v, int y, int z) { return y - getMinY() + getMinW(); }

	@Override
	default int getMaxWAtVYZ(int v, int y, int z) { return v - getMinV() + getMinW(); }

	@Override
	default int getMinWAtXYZ(int x, int y, int z) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxWAtXYZ(int x, int y, int z) { return getMinW() + getSize() - 1; }

	@Override
	default int getMinW(int v, int x, int y, int z) { return x - getMinX() + getMinW(); }

	@Override
	default int getMaxW(int v, int x, int y, int z) { return v - getMinV() + getMinW(); }

	@Override
	default int getMaxX() { return getMinX() + getSize() - 1; }

	@Override
	default int getMinXAtV(int v) { return getMinX(); }

	@Override
	default int getMaxXAtV(int v) { return v - getMinV() + getMinX(); }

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
	default int getMinXAtVW(int v, int w) { return getMinX(); }

	@Override
	default int getMaxXAtVW(int v, int w) { return w - getMinW() + getMinX(); }

	@Override
	default int getMinXAtVY(int v, int y) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtVY(int v, int y) { return v - getMinV() + getMinX(); }

	@Override
	default int getMinXAtVZ(int v, int z) { return z - getMinZ() + getMinX(); }

	@Override
	default int getMaxXAtVZ(int v, int z) { return v - getMinV() + getMinX(); }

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
	default int getMinXAtVWY(int v, int w, int y) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtVWY(int v, int w, int y) { return w - getMinW() + getMinX(); }

	@Override
	default int getMinXAtVWZ(int v, int w, int z) { return z - getMinZ() + getMinX(); }

	@Override
	default int getMaxXAtVWZ(int v, int w, int z) { return w - getMinW() + getMinX(); }

	@Override
	default int getMinXAtVYZ(int v, int y, int z) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtVYZ(int v, int y, int z) { return v - getMinV() + getMinX(); }

	@Override
	default int getMinXAtWYZ(int w, int y, int z) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxXAtWYZ(int w, int y, int z) { return w - getMinW() + getMinX(); }

	@Override
	default int getMinX(int v, int w, int y, int z) { return y - getMinY() + getMinX(); }

	@Override
	default int getMaxX(int v, int w, int y, int z) { return w - getMinW() + getMinX(); }

	@Override
	default int getMaxY() { return getMinY() + getSize() - 1; }

	@Override
	default int getMinYAtV(int v) { return getMinY(); }

	@Override
	default int getMaxYAtV(int v) { return v - getMinV() + getMinY(); }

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
	default int getMinYAtVW(int v, int w) { return getMinY(); }

	@Override
	default int getMaxYAtVW(int v, int w) { return w - getMinW() + getMinY(); }

	@Override
	default int getMinYAtVX(int v, int x) { return getMinY(); }

	@Override
	default int getMaxYAtVX(int v, int x) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinYAtVZ(int v, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtVZ(int v, int z) { return v - getMinV() + getMinY(); }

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
	default int getMinYAtVWX(int v, int w, int x) { return getMinY(); }

	@Override
	default int getMaxYAtVWX(int v, int w, int x) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinYAtVWZ(int v, int w, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtVWZ(int v, int w, int z) { return w - getMinW() + getMinY(); }

	@Override
	default int getMinYAtVXZ(int v, int x, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtVXZ(int v, int x, int z) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinYAtWXZ(int w, int x, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxYAtWXZ(int w, int x, int z) { return x - getMinX() + getMinY(); }

	@Override
	default int getMinY(int v, int w, int x, int z) { return z - getMinZ() + getMinY(); }

	@Override
	default int getMaxY(int v, int w, int x, int z) { return x - getMinX() + getMinY(); }

	@Override
	default int getMaxZ() { return getMinZ() + getSize() - 1; }

	@Override
	default int getMinZAtV(int v) { return getMinZ(); }

	@Override
	default int getMaxZAtV(int v) { return v - getMinV() + getMinZ(); }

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
	default int getMinZAtVW(int v, int w) { return getMinZ(); }

	@Override
	default int getMaxZAtVW(int v, int w) { return w - getMinW() + getMinZ(); }

	@Override
	default int getMinZAtVX(int v, int x) { return getMinZ(); }

	@Override
	default int getMaxZAtVX(int v, int x) { return x - getMinX() + getMinZ(); }

	@Override
	default int getMinZAtVY(int v, int y) { return getMinZ(); }

	@Override
	default int getMaxZAtVY(int v, int y) { return y - getMinY() + getMinZ(); }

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
	default int getMinZAtVWX(int v, int w, int x) { return getMinZ(); }

	@Override
	default int getMaxZAtVWX(int v, int w, int x) { return x - getMinX() + getMinZ(); }

	@Override
	default int getMinZAtVWY(int v, int w, int y) { return getMinZ(); }

	@Override
	default int getMaxZAtVWY(int v, int w, int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMinZAtVXY(int v, int x, int y) { return getMinZ(); }

	@Override
	default int getMaxZAtVXY(int v, int x, int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMinZAtWXY(int w, int x, int y) { return getMinZ(); }

	@Override
	default int getMaxZAtWXY(int w, int x, int y) { return y - getMinY() + getMinZ(); }

	@Override
	default int getMinZ(int v, int w, int x, int y) { return getMinZ(); }

	@Override
	default int getMaxZ(int v, int w, int x, int y) { return y - getMinY() + getMinZ(); }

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
		return new Coordinates(new int[] {getMinV(), getMinW(), getMinX(), getMinY(), getMinZ()});
	}

}
