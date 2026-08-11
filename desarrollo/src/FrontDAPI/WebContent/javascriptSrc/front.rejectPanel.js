Ext.define('front.rejectPanel', {
	extend:'Ext.form.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			anchor:'100% 100%',
			fieldDefaults: {
				labelAlign: 'top'
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: 10,
		    items: [       	        
					{  
						xtype: 'form',
						id: me.id+'_warrantFormWithoutFile',
						defaults: {
							// applied to each contained panel
							labelAlign: 'top',
							width: '95%'
						},
						items: 
						[ 		            	        
			            	{
								width: '100%',
								height:'95%',
								id: me.id+'_rejectTextArea',
							    xtype: 'textareafield', 							        
							    fieldLabel: '<b>Motivo del rechazo</b>',
							    allowBlank: false,
							    allowOnlyWhitespace:false,
							    maxLength: 500,
							    enforceMaxLength: true
							}
					    ]
			            
					}
							
		       ]
		            
		});
		
		me.callParent(arguments);
		
	}
});
