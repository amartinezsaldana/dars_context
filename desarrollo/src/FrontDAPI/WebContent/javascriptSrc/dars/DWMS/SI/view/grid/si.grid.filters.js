/**
 * Clase js en la que se definen los preFiltrados para la carga de los diferentes tipos de grid
 */

sgi.gridConfig_FilterEditing = [{
	property: 'STATE_ID',
	operator: '=',
	value: sgi.states.editing,
	dbTable: 'INCIDENCES',
	type: 'NUMERIC'
	}];

sgi.gridConfig_FilterOpen = [{
	property: 'STATE_ID',
	operator: '=',
	value: sgi.states.open,
	dbTable: 'INCIDENCES',
	type: 'NUMERIC'
	}];

sgi.gridConfig_FilterChecked = [{
	property: 'STATE_ID',
	operator: '=',
	value: sgi.states.checked,
	dbTable: 'INCIDENCES',
	type: 'NUMERIC'
	}];

sgi.gridConfig_FilterConfirm = [{
	property: 'STATE_ID',
	operator: '=',
	value: sgi.states.confirmed,
	dbTable: 'INCIDENCES',
	type: 'NUMERIC'
	}];

sgi.gridConfig_FilterReject = [{
	property: 'STATE_ID',
	operator: '=',
	value: sgi.states.rejected,
	dbTable: 'INCIDENCES',
	type: 'NUMERIC'
	}];

sgi.gridConfig_FilterClose = [{
	property: 'STATE_ID',
	operator: '=',
	value: sgi.states.closed,
	dbTable: 'INCIDENCES',
	type: 'NUMERIC'
	}];

