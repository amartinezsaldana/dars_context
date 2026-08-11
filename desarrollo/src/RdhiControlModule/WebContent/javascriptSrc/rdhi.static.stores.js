/**************** STORE PARA SALUTATION **************************/
rdhi.StoreSalutation = Ext.create('Ext.data.Store', {
    fields: ['id','salutation'],
    data : [
        {"id":"Sr.", "salutation":"Sr."},
        {"id":"Sra.", "salutation":"Sra."}
    ]
});

/************ STORE PARA TIPO DE NUMERO DE SERIE *****************/
rdhi.StoreSerialType = Ext.create('Ext.data.Store', {
    fields: ['id','type'],
    data : [
        {"id":"IMEI", "type":"IMEI"},
        {"id":"MAC", "type":"MAC"},
        {"id":"Desconocido", "type":"Desconocido"}
    ]
});

/************ STORE PARA MAPDATUM *****************/
rdhi.StoreMapDatum = Ext.create('Ext.data.Store', {
    fields: ['id','mapDatum'],
    data : [
        {"id":"WGS84", "mapDatum":"WGS84"},
        {"id":"eTRS89", "mapDatum":"eTRS89"},
        {"id":"REGCAN95", "mapDatum":"REGCAN95 (no soportado por XSD)"}
    ]
});