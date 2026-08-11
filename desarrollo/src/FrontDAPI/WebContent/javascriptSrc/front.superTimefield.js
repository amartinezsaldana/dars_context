Ext.define('front.fieldate',{
	extend: 'Ext.form.field.Date',
	alias: 'widget.customFieldDate',
	initComponent: function() {
		var datepicker = this;
		Ext.apply(datepicker, {
			labelSeparator : "",
			dateRangeMin: '',
			readOnly: false,
			editable: true,
			focus: function(datefield,event,eOpts)
			{
				if(!datefield.readOnly && datefield.editable){
					datefield.expand();
				}
			}
		});

		datepicker.callParent([arguments]);	
	}
});


Ext.define('front.timefield',{
	extend: 'Ext.form.field.Time',
	alias: 'widget.customFieldTime',
	initComponent: function() {
		var timefield = this;
		Ext.apply(timefield, {
			labelSeparator : "",
			readOnly: false,
			editable: true,
			format: 'H:i:s',
			minValue: '00:00:00',
       	 	maxValue: '23:59:59',
			focus: function(datefield,event,eOpts)
			{
				if(!datefield.readOnly && datefield.editable){
					datefield.expand();
				}
			}
		});

		timefield.callParent([arguments]);	
	}
});