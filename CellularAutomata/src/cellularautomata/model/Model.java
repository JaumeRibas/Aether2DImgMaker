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

import java.util.function.Consumer;

import cellularautomata.Coordinates;
import cellularautomata.PartialCoordinates;
import cellularautomata.Utils;

/**
 * A model consisting of a finite region of an n-dimensional grid whose shape, size and configuration evolve in discrete time steps.
 * The shape of the region always meets the condition that no line overlaps with it along more than one segment.
 *  
 * @author Jaume
 *
 */
public interface Model {
	
	/**
	 * Returns the dimension of the grid that contains this region.
	 * 
	 * @return the dimension of the grid containing this region.
	 */
	int getGridDimension();
	
	/**
	 * <p>Returns the label of the given axis. This method can be called on model cross sections to keep track of the original axes.
	 * It is not defined to call this method with an {@code axis} outside the [0, ({@link #getGridDimension()} - 1)] range.</p>
	 * 
	 * @param axis the index of the axis whose label is requested.
	 * @return the label
	 */
	default String getAxisLabel(int axis) {
		return Utils.getAxisLabel(getGridDimension(), axis);
	}
	
	/**
	 * <p>Returns the max coordinate of the region on the given axis.
	 * It is not defined to call this method with an {@code axis} outside the [0, ({@link #getGridDimension()} - 1)] range.</p>
	 * 
	 * @param axis the index of the axis on which the max coordinate is requested.
	 * @return the max coordinate
	 */
	int getMaxCoordinate(int axis);
	
	/**
	 * <p>Returns the local max coordinate of the region on the given axis at the given coordinates.
	 * The coordinate of the axis whose bound is being requested is ignored.
	 * {@link null} coordinate values can be used to indicate no restriction on one or more axes.</p>
	 * 
	 * <p>It is not defined to call this method with either an {@code axis} outside the range {@code [0, (}{@link #getGridDimension()}{@code - 1)]} or {@code null} {@code coordinates} or {@code coordinates} with a {@link PartialCoordinates#getCount()} different from this model's {@link #getGridDimension()}.
	 * It is also not defined to call this method with a set of coordinates outside the bounds of the region.
	 * These bounds are obtained by first calling the {@link #getMaxCoordinate(int axis)} and {@link #getMinCoordinate(int axis)} to get the global bounds on one axis. 
	 * And progressively narrowing down the coordinates by calling {@link #getMaxCoordinate(int axis, PartialCoordinates coordinates)} 
	 * and {@link #getMinCoordinate(int axis, PartialCoordinates coordinates)} adding one extra coordinate value in every call. 
	 * This extra coordinate being within the bounds obtained in previous calls.</p>
	 * 
	 * <p>For example, consider a region in a 3D grid, assuming <strong>{@code x}</strong>, <strong>{@code y}</strong> and <strong>{@code z}</strong> to be the axis {@code 0}, {@code 1} and {@code 2} respectively:</p>
	 * <ol>
	 * <li>Get the global bounds of the region on the <strong>{@code z}</strong> axis:
	 * <ul>
	 * <li>{@code getMaxCoordinate(2) = 5}</li>
	 * <li>{@code getMinCoordinate(2) = 1}</li>
	 * </ul>
	 * Result: {@code 1 <= z <= 5}</li>
	 * <li>Using the global <strong>{@code z}</strong> bounds, get the local <strong>{@code y}</strong> bounds where <strong>{@code z}</strong> = 3:
	 * <ul>
	 * <li>{@code getMaxCoordinate(1, new PartialCoordinates(null, null, 3)) = 12}</li>
	 * <li>{@code getMinCoordinate(1, new PartialCoordinates(null, null, 3)) = 10}</li>
	 * </ul>
	 * Result: {@code 10 <= localY <= 12}</li>
	 * <li>Using both the global <strong>{@code z}</strong> bounds and the local <strong>{@code y}</strong> bounds obtained, 
	 * get the local <strong>{@code x}</strong> bounds where <strong>{@code z}</strong> = 3 and <strong>{@code y}</strong> = 11:
	 * <ul>
	 * <li>{@code getMaxCoordinate(0, new PartialCoordinates(null, 11, 3))}</li>
	 * <li>{@code getMinCoordinate(0, new PartialCoordinates(null, 11, 3))}</li>
	 * </ul></li>
	 * </ol>
	 * 
	 * @param axis the index of the axis on which the max coordinate is requested.
	 * @param coordinates a {@link PartialCoordinates} object.
	 * @return the max coordinate
	 */
	default int getMaxCoordinate(int axis, PartialCoordinates coordinates) {
		return getMaxCoordinate(axis);
	}
	
	/**
	 * <p>Returns the min coordinate of the region on the given axis.
	 * It is not defined to call this method with an {@code axis} outside the [0, ({@link #getGridDimension()} - 1)] range.</p>
	 * 
	 * @param axis the index of the axis on which the min coordinate is requested.
	 * @return the min coordinate
	 */
	int getMinCoordinate(int axis);
	
	/**
	 * <p>Returns the local min coordinate of the region on the given axis at the given coordinates.
	 * The coordinate of the axis whose bound is being requested is ignored.
	 * {@link null} coordinate values can be used to indicate no restriction on one or more axes.</p>
	 * 
	 * <p>It is not defined to call this method with either an {@code axis} outside the range {@code [0, (}{@link #getGridDimension()}{@code - 1)]} or {@code null} {@code coordinates} or {@code coordinates} with a {@link PartialCoordinates#getCount()} different from this model's {@link #getGridDimension()}.
	 * It is also not defined to call this method with a set of coordinates outside the bounds of the region.
	 * These bounds are obtained by first calling the {@link #getMaxCoordinate(int axis)} and {@link #getMinCoordinate(int axis)} to get the global bounds on one axis. 
	 * And progressively narrowing down the coordinates by calling {@link #getMaxCoordinate(int axis, PartialCoordinates coordinates)} 
	 * and {@link #getMinCoordinate(int axis, PartialCoordinates coordinates)} adding one extra coordinate value in every call. 
	 * This extra coordinate being within the bounds obtained in previous calls.</p>
	 * 
	 * <p>For example, consider a region in a 3D grid, assuming <strong>{@code x}</strong>, <strong>{@code y}</strong> and <strong>{@code z}</strong> to be the axis {@code 0}, {@code 1} and {@code 2} respectively:</p>
	 * <ol>
	 * <li>Get the global bounds of the region on the <strong>{@code z}</strong> axis:
	 * <ul>
	 * <li>{@code getMaxCoordinate(2) = 5}</li>
	 * <li>{@code getMinCoordinate(2) = 1}</li>
	 * </ul>
	 * Result: {@code 1 <= z <= 5}</li>
	 * <li>Using the global <strong>{@code z}</strong> bounds, get the local <strong>{@code y}</strong> bounds where <strong>{@code z}</strong> = 3:
	 * <ul>
	 * <li>{@code getMaxCoordinate(1, new PartialCoordinates(null, null, 3)) = 12}</li>
	 * <li>{@code getMinCoordinate(1, new PartialCoordinates(null, null, 3)) = 10}</li>
	 * </ul>
	 * Result: {@code 10 <= localY <= 12}</li>
	 * <li>Using both the global <strong>{@code z}</strong> bounds and the local <strong>{@code y}</strong> bounds obtained, 
	 * get the local <strong>{@code x}</strong> bounds where <strong>{@code z}</strong> = 3 and <strong>{@code y}</strong> = 11:
	 * <ul>
	 * <li>{@code getMaxCoordinate(0, new PartialCoordinates(null, 11, 3))}</li>
	 * <li>{@code getMinCoordinate(0, new PartialCoordinates(null, 11, 3))}</li>
	 * </ul></li>
	 * </ol>
	 * 
	 * @param axis the index of the axis on which the min coordinate is requested.
	 * @param coordinates a {@link PartialCoordinates} object.
	 * @return the min coordinate
	 */
	default int getMinCoordinate(int axis, PartialCoordinates coordinates) {
		return getMinCoordinate(axis);
	}
	
	/**
	 * Feeds the coordinates of every position of the region to the consumer.
	 * 
	 * @param consumer
	 */
	default void forEachPosition(Consumer<? super Coordinates> consumer) {
		if (consumer == null) {
			throw new IllegalArgumentException("The consumer cannot be null.");
		}
		int dimension = getGridDimension();
		int[] coordinates = new int[dimension];
		if (dimension == 0) {
			consumer.accept(new Coordinates(coordinates));
		} else {
			Integer[] partialCoordinates = new Integer[dimension];
			int[] maxCoords = new int[dimension];
			int currentAxis = dimension - 1;
			boolean isBeginningOfLoop = true;
			do {
				if (currentAxis == 0) {
					PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
					int minCoord = getMinCoordinate(0, partialCoordinatesObj);
					int maxCoord = getMaxCoordinate(0, partialCoordinatesObj);
					for (int currentCoordinate = minCoord; currentCoordinate != maxCoord; currentCoordinate++) {
						coordinates[0] = currentCoordinate;
						consumer.accept(new Coordinates(coordinates));
					}
					//to prevent infinite loop if maxCoord is equal to Integer.MAX_VALUE
					coordinates[0] = maxCoord;
					consumer.accept(new Coordinates(coordinates));
					isBeginningOfLoop = false;
					currentAxis++;
				} else if (isBeginningOfLoop) {
					PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
					int localMinCoord = getMinCoordinate(currentAxis, partialCoordinatesObj);
					maxCoords[currentAxis] = getMaxCoordinate(currentAxis, partialCoordinatesObj);
					coordinates[currentAxis] = localMinCoord;
					partialCoordinates[currentAxis] = localMinCoord;
					currentAxis--;
				} else {
					int currentCoordinate = coordinates[currentAxis];
					if (currentCoordinate < maxCoords[currentAxis]) {
						isBeginningOfLoop = true;
						currentCoordinate++;
						coordinates[currentAxis] = currentCoordinate;
						partialCoordinates[currentAxis] = currentCoordinate;
						currentAxis--;
					} else {
						partialCoordinates[currentAxis] = null;
						currentAxis++;
					}
				}
			} while (currentAxis < dimension);
		}
	}
	
	/**
	 * Feeds the coordinates of every position of the region to the consumer.
	 * The axes are traversed in the supplied order.
	 * 
	 * @param consumer
	 * @param axesOrder
	 */
	default void forEachPosition(Consumer<? super Coordinates> consumer, int[] axesOrder) {
		if (consumer == null) {
			throw new IllegalArgumentException("The consumer cannot be null.");
		}
		if (axesOrder == null) {
			throw new IllegalArgumentException("The axes order cannot be null.");
		}
		int dimension = getGridDimension();
		if (axesOrder.length != dimension) {
			throw new IllegalArgumentException("The axes order array's length must be equal to the grid's dimension.");
		}
		for (int axis = 0; axis != dimension; axis++) {
			int i = 0;
			while (i != dimension && axesOrder[i] != axis) { i++; }
			if (i == dimension) {
				throw new IllegalArgumentException("The axes order array must contain all axes.");
			}
		}
		int[] coordinates = new int[dimension];
		if (dimension == 0) {
			consumer.accept(new Coordinates(coordinates));
		} else {
			Integer[] partialCoordinates = new Integer[dimension];
			int[] maxCoords = new int[dimension];
			int i = dimension - 1;
			boolean isBeginningOfLoop = true;
			do {
				if (i == 0) {
					PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
					int minCoord = getMinCoordinate(axesOrder[0], partialCoordinatesObj);
					int maxCoord = getMaxCoordinate(axesOrder[0], partialCoordinatesObj);
					for (int currentCoordinate = minCoord; currentCoordinate != maxCoord; currentCoordinate++) {
						coordinates[axesOrder[0]] = currentCoordinate;
						consumer.accept(new Coordinates(coordinates));
					}
					//to prevent infinite loop if maxCoord is equal to Integer.MAX_VALUE
					coordinates[axesOrder[0]] = maxCoord;
					consumer.accept(new Coordinates(coordinates));
					isBeginningOfLoop = false;
					i++;
				} else if (isBeginningOfLoop) {
					PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
					int localMinCoord = getMinCoordinate(axesOrder[i], partialCoordinatesObj);
					maxCoords[i] = getMaxCoordinate(axesOrder[i], partialCoordinatesObj);
					coordinates[axesOrder[i]] = localMinCoord;
					partialCoordinates[axesOrder[i]] = localMinCoord;
					i--;
				} else {
					int currentCoordinate = coordinates[axesOrder[i]];
					if (currentCoordinate < maxCoords[i]) {
						isBeginningOfLoop = true;
						currentCoordinate++;
						coordinates[axesOrder[i]] = currentCoordinate;
						partialCoordinates[axesOrder[i]] = currentCoordinate;
						i--;
					} else {
						partialCoordinates[axesOrder[i]] = null;
						i++;
					}
				}
			} while (i < dimension);
		}
	}
	
	/**
	 * Feeds the coordinates of every even position of the region to the consumer.
	 * 
	 * @param consumer
	 */
	default void forEachEvenPosition(Consumer<? super Coordinates> consumer) {
		if (consumer == null) {
			throw new IllegalArgumentException("The consumer cannot be null.");
		}
		int dimension = getGridDimension();
		int[] coordinates = new int[dimension];
		if (dimension == 0) {
			consumer.accept(new Coordinates(coordinates));			
		} else {
			Integer[] partialCoordinates = new Integer[dimension];
			int[] maxCoords = new int[dimension];
			int currentAxis = dimension - 1;
			boolean isBeginningOfLoop = true;
			do {
				if (currentAxis == 0) {
					PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
					int minCoord = getMinCoordinate(0, partialCoordinatesObj);
					int maxCoord = getMaxCoordinate(0, partialCoordinatesObj);
					int currentCoordinate = minCoord;
					coordinates[0] = currentCoordinate;
					if (!Utils.isEvenPosition(coordinates)) {
						currentCoordinate++;
					}
					for (; currentCoordinate <= maxCoord; currentCoordinate += 2) {//TODO fix infinite loop if maxCoord >= Integer.MAX_VALUE - 1
						coordinates[0] = currentCoordinate;
						consumer.accept(new Coordinates(coordinates));
					}
					isBeginningOfLoop = false;
					currentAxis++;
				} else if (isBeginningOfLoop) {
					PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
					int localMinCoord = getMinCoordinate(currentAxis, partialCoordinatesObj);
					maxCoords[currentAxis] = getMaxCoordinate(currentAxis, partialCoordinatesObj);
					coordinates[currentAxis] = localMinCoord;
					partialCoordinates[currentAxis] = localMinCoord;
					currentAxis--;
				} else {
					int currentCoordinate = coordinates[currentAxis];
					if (currentCoordinate < maxCoords[currentAxis]) {
						isBeginningOfLoop = true;
						currentCoordinate++;
						coordinates[currentAxis] = currentCoordinate;
						partialCoordinates[currentAxis] = currentCoordinate;
						currentAxis--;
					} else {
						partialCoordinates[currentAxis] = null;
						currentAxis++;
					}
				}
			} while (currentAxis < dimension);
		}
	}
	
	/**
	 * Feeds the coordinates of every odd position of the region to the consumer.
	 * 
	 * @param consumer
	 */
	default void forEachOddPosition(Consumer<? super Coordinates> consumer) {
		if (consumer == null) {
			throw new IllegalArgumentException("The consumer cannot be null.");
		}
		int dimension = getGridDimension();
		int[] coordinates = new int[dimension];
		Integer[] partialCoordinates = new Integer[dimension];
		int[] maxCoords = new int[dimension];
		int currentAxis = dimension - 1;
		boolean isBeginningOfLoop = true;
		do {
			if (currentAxis == 0) {
				PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
				int minCoord = getMinCoordinate(0, partialCoordinatesObj);
				int maxCoord = getMaxCoordinate(0, partialCoordinatesObj);
				int currentCoordinate = minCoord;
				coordinates[0] = currentCoordinate;
				if (Utils.isEvenPosition(coordinates)) {
					currentCoordinate++;
				}
				for (; currentCoordinate <= maxCoord; currentCoordinate += 2) {//TODO fix infinite loop if maxCoord >= Integer.MAX_VALUE - 1
					coordinates[0] = currentCoordinate;
					consumer.accept(new Coordinates(coordinates));
				}
				isBeginningOfLoop = false;
				currentAxis++;
			} else if (isBeginningOfLoop) {
				PartialCoordinates partialCoordinatesObj = new PartialCoordinates(partialCoordinates);
				int localMinCoord = getMinCoordinate(currentAxis, partialCoordinatesObj);
				maxCoords[currentAxis] = getMaxCoordinate(currentAxis, partialCoordinatesObj);
				coordinates[currentAxis] = localMinCoord;
				partialCoordinates[currentAxis] = localMinCoord;
				currentAxis--;
			} else {
				int currentCoordinate = coordinates[currentAxis];
				if (currentCoordinate < maxCoords[currentAxis]) {
					isBeginningOfLoop = true;
					currentCoordinate++;
					coordinates[currentAxis] = currentCoordinate;
					partialCoordinates[currentAxis] = currentCoordinate;
					currentAxis--;
				} else {
					partialCoordinates[currentAxis] = null;
					currentAxis++;
				}
			}
		} while (currentAxis < dimension);
	}	
	
	/**
	 * Checks whether or not a set of coordinates are within the grid bounds.
	 * 
	 * @param coordinates
	 * @return
	 */
	default boolean isWithinBounds(Coordinates coordinates) {
		int coordCount = coordinates.getCount();
		Integer[] partialCoordinates = new Integer[coordCount];
		for (int axis = 0; axis < coordCount; axis++) {
			int coord = coordinates.get(axis);
			PartialCoordinates pc = new PartialCoordinates(partialCoordinates);
			if (coord < getMinCoordinate(axis, pc) || coord > getMaxCoordinate(axis, pc)) {
				return false;
			}
			partialCoordinates[axis] = coord;
		}
		return true;
	}	
	
	/**
	 * Checks whether or not a set of partial coordinates are within the grid bounds.
	 * 
	 * @param coordinates
	 * @return
	 */
	default boolean isWithinBounds(PartialCoordinates coordinates) {
		int coordCount = coordinates.getCount();
		Integer[] partialCoordinates = new Integer[coordCount];
		for (int axis = 0; axis < coordCount; axis++) {
			Integer coord = coordinates.get(axis);
			if (coord != null) {
				PartialCoordinates pc = new PartialCoordinates(partialCoordinates);
				if (coord < getMinCoordinate(axis, pc) || coord > getMaxCoordinate(axis, pc)) {
					return false;
				}
				partialCoordinates[axis] = coord;
			}
		}
		return true;
	}
	
	/**
	 * <p>Returns a decorated {@link Model} with the passed bounds.
	 * It is not defined to call this method with coordinates outside the bounds of the region.</p>
	 * 
	 * @param minCoordinates
	 * @param maxCoordinates
	 * @return a {@link Model} decorating the current grid 
	 */
	default Model subsection(PartialCoordinates minCoordinates, PartialCoordinates maxCoordinates) {
		return new SubModel<Model>(this, minCoordinates, maxCoordinates);
	}
	
	/**
	 * <p>Returns a decorated {@link Model} with one fewer dimension that the current one consisting of the current model's coordinates where the {@code axis = coordinate}.
	 * It is important to note that the numeric indexes of the axes in the returned cross section are independent from those of the axes in the original model (e.g. the cross section's 0 axis might not correspond to the original model's 0 axis). Only their labels are preserved (see {@link #getAxisLabel(int axis)}).</p><!-- TODO elaborate-->
	 * 
	 * <p>It is not defined to call this method with an {@code axis} outside the [0, ({@link #getGridDimension()} - 1)] range.
	 * It is also not defined to call this method with a {@code coordinate} outside the [{@link #getMinCoordinate(axis)}, {@link #getMaxCoordinate(axis)}] range.</p>
	 * 
	 * @param axis
	 * @param coordinate
	 * @return a {@link Model} decorating the current one
	 */
	default Model crossSection(int axis, int coordinate) {
		return new ModelCrossSection<Model>(this, axis, coordinate);
	}
	
	default Model crossSection(PartialCoordinates coordinates) {
		Model result = this;
		for (int axis = coordinates.getCount() - 1; axis != -1; axis--) {
			Integer coordinate = coordinates.get(axis);
			if (coordinate != null) {
				result = result.crossSection(axis, coordinate);
			}
		}
		return result;
	}
	
	/**
	 * <p>Returns a {@link Model} with one fewer dimension consisting of the current model's coordinates where the {@code secondAxis} coordinate is either equal to the {@code firstAxis} coordinate (if the {@code positiveSlope} is {@code true}) or its additive inverse (if the {@code positiveSlope} is {@code false}), plus an {@code offset}.
	 * It is important to note that the numeric indexes of the axes in the returned cross section are independent from those of the axes in the original model (e.g. the cross section's 0 axis might not correspond to the original model's 0 axis). Only their labels are preserved (see {@link #getAxisLabel(int axis)}).</p><!-- TODO elaborate-->
	 * 
	 * <p>It is not defined to call this method with axes outside the [0, ({@link #getGridDimension()} - 1)] range.
	 * It is also not defined to call this method with a {@code firstAxis} equal to the {@code secondAxis}.</p>
	 * 
	 * @param firstAxis
	 * @param secondAxis
	 * @param positiveSlope
	 * @param offset
	 * @return a {@link Model} decorating the current one
	 */
	default Model diagonalCrossSection(int firstAxis, int secondAxis, boolean positiveSlope, int offset) {
		return new ModelDiagonalCrossSection<Model>(this, firstAxis, secondAxis, positiveSlope, offset);
	}
	
	/**
	 * Computes the next step of the model and returns whether or not the state changed.
	 * Some implementations may choose not to check for state changes and return {@link null} instead.
	 *  
	 * @return {@link Boolean#TRUE} if the state changed, {@link Boolean#FALSE} if it didn't or {@link null} in case it is unknown
	 * @throws Exception 
	 */
	Boolean nextStep() throws Exception;
	
	/**
	 * Returns whether or not the state changed between the current and previous step of the model, or {@link null} if it is unknown or the current step is the first one. 
	 *  
	 * @return {@link Boolean#TRUE} if the state changed, {@link Boolean#FALSE} if it didn't or {@link null} in case it is unknown or it is the first step
	 */
	Boolean isChanged();
	
	/**
	 * Returns the current step
	 * 
	 * @return the current step
	 */
	long getStep();
	
	/**
	 * Return the model's name in a format that can be used in file names
	 * 
	 * @return the name
	 */
	String getName();
	
	/**
	 * Return the model's name and configuration as a folder and subfolder(s) path.
	 * 
	 * @return the path
	 */
	String getSubfolderPath();
	
	/**
	 * Backs up the state of the model to a file or folder for future restoration.<br/>
	 * The state can be restored passing a path to this file or folder to the constructor.<br/>
	 * 
	 * @param backupPath the storage location where the backup will be stored
	 * @param backupName the name of the backup
	 * @throws Exception
	 */
	void backUp(String backupPath, String backupName) throws Exception;
	
}
