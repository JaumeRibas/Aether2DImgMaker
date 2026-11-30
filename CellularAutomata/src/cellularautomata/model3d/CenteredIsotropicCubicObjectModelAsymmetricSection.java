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
package cellularautomata.model3d;

import cellularautomata.model.CenteredIsotropicHypercubicObjectModelAsymmetricSection;

public interface CenteredIsotropicCubicObjectModelAsymmetricSection<Object_Type> extends IsotropicCubicObjectModelAsymmetricSection<Object_Type>, CenteredIsotropicCubicModelAsymmetricSection, CenteredIsotropicHypercubicObjectModelAsymmetricSection<Object_Type> {

	@Override
	default ObjectModel3D<Object_Type> wholeIsotropicModel() {
		return new CenteredIsotropicCubicObjectModel<CenteredIsotropicCubicObjectModelAsymmetricSection<Object_Type>, Object_Type>(this);
	}
}
