INSERT INTO INC_ATTACHMENT_TYPES (ATTACH_TYPE_PK_ID, ATTACH_TYPE_DESC, ATTACH_TYPE_SHOW) VALUES (1,'Identificador para adjuntos de la incidencia', 'ADJUNTO');
INSERT INTO INC_ATTACHMENT_TYPES (ATTACH_TYPE_PK_ID, ATTACH_TYPE_DESC, ATTACH_TYPE_SHOW) VALUES (2,'Identificador para adjuntos de rechazo de la incidencia', 'ADJ_RECHAZO');
INSERT INTO INC_ATTACHMENT_TYPES (ATTACH_TYPE_PK_ID, ATTACH_TYPE_DESC, ATTACH_TYPE_SHOW) VALUES (3, 'Identificador para adjuntos de cierre de la incidencia', 'ADJ_CIERRE');

INSERT INTO INC_COMMENT_TYPES (COM_TYPE_PK_ID, COM_TYPE_DESC, COM_TYPE_SHOW) VALUES (1, 'Identificador para comentarios de la incidencia' ,'COMENTARIO');
INSERT INTO INC_COMMENT_TYPES (COM_TYPE_PK_ID, COM_TYPE_DESC, COM_TYPE_SHOW) VALUES (2, 'Identificador para comentarios de rechazo de la incidencia', 'COM_RECHAZO');
INSERT INTO INC_COMMENT_TYPES (COM_TYPE_PK_ID, COM_TYPE_DESC, COM_TYPE_SHOW) VALUES (3, 'Identificador para comentarios de cierre de una incidencia', 'COM_CIERRE');

INSERT INTO INC_STATES (STATE_PK_ID, STATE_DESC, STATE_SHOW) VALUES (1, 'Estado para incidencia en edición' ,'Editando');
INSERT INTO INC_STATES (STATE_PK_ID, STATE_DESC, STATE_SHOW) VALUES (2, 'Estado para incidencia abierta','Abierta');
INSERT INTO INC_STATES (STATE_PK_ID, STATE_DESC, STATE_SHOW) VALUES (3, 'Estado para incidencia en trámite', 'En Trámite');
INSERT INTO INC_STATES (STATE_PK_ID, STATE_DESC, STATE_SHOW) VALUES (4, 'Estado para incidencia rechazada', 'Rechazada');
INSERT INTO INC_STATES (STATE_PK_ID, STATE_DESC, STATE_SHOW) VALUES (5, 'Estado para incidencia ', 'Cerrada');

INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (1, 'Incidencia sobre una petición de intervención de datos' ,'Incidencia ILC');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (2, 'Incidencia sobre una petición de conservación de datos' ,'Incidencia CD');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (3, 'Incidencia de Hardware' ,'HARDWARE');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (4, 'Incidencia de Software' ,'SOFTWARE');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (5, 'Incidencia sobre el sistema de DARS' ,'DARS');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (6, 'Reiteración sobre una petición de intervención de datos' ,'Reiteración ILC');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (7, 'Reiteración de una incidencia de conservación de datos' ,'Reiteración CD');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (8, 'Incidencia sobre BlackBerry' ,'Blackberry');
INSERT INTO INC_TYPES(INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW) VALUES (9, 'Incidencia genérica' ,'Otras');