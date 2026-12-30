'use strict';

app.controller('dbdataListCtrl', function($scope, toaster, $state, $rootScope, $filter, $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, validationService) {

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.isDelete = true;

    $scope.numPages = 0
    $scope.isEdit = false;

    $scope.dbdata = {
        schematype : 'public',
        tabletype : 'BASE TABLE',
        table : ''
    }

    $scope.getList = function() {
        $http.get('app/portMaster/getOnloadVal').success(function(result) {
            if (result) {
                console.log(result);
                $scope.schematypeList = result.schematypeList;
                $scope.typeList = result.tabletypeList;
                $scope.tableList = result.tableList;
            }
        });
    };

    $scope.getList();

    $scope.$watchCollection('[dbdata.schematype, dbdata.tabletype]', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($scope.dbdata.schematype == "") {
                logger.logError("Please select Schema Type..!!");
            } else if ($scope.dbdata.tabletype == "") {
                logger.logError("Please select Type..!!");
            } else {
                $scope.gettable(newValue[0], newValue[1]);
                $scope.tabletype = '';
            }

        }
    });

    $scope.gettable = function(schematype, tabletype) {
        var url = 'app/portMaster/gettableList?schematype=' + schematype + '&tabletype=' + tabletype;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success) {
                $scope.tableList = data.tableList;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    /*   $scope.$watchCollection('[dbdata.schematype, dbdata.tabletype, dbdata.table]', function(newVal,oldVal) {
     if( $scope.dbdata.schematype !="" && $scope.dbdata.tabletype != ""  && $scope.dbdata.table != ""){
    
     var dataUrl = 'app/portMaster/getdbscript?schematype=' + $scope.dbdata.schematype + '&tabletype=' + $scope.dbdata.tabletype+ '&table=' + $scope.dbdata.table;
     $http.get(dataUrl).success(function(datas) {
     if (datas.success) {
     $scope.formList = datas.lFormMasterBean;
     } else {
     logger.logError("Unable to get data");
     }
     });
     }
     }); */

    $scope.save = function() {
        $scope.dbdata.querycheck = '';
        $('#queryEditorGrid').jqGrid('clearGridData');
        $scope.rowCollection = [];
        if ($scope.dbdata.schematype == "") {
            logger.logError("Please select Schema Type..!!");
        } else if ($scope.dbdata.tabletype == "") {
            logger.logError("Please select Type..!!");
        } else if ($scope.dbdata.table == "") {
            logger.logError("Please select Table/View/Function..!!");
        } else {
            var SaveData = $scope.dbdata;
            var myURL = 'app/portMaster/getdbscript';
            $http({
                url : myURL,
                data : SaveData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                debugger;
                if (data.success == true) {
                    if ($scope.dbdata.tabletype != 'FUNCTION') {
                        $scope.rowCollection = data.lgllist;

                        jQuery('#queryEditorGrid').jqGrid('clearGridData').jqGrid('setGridParam', {
                            data : data.lgllist,
                            datatype : 'json'
                        }).trigger('reloadGrid');//    $scope.populateGeneralLedgerGrid1(data);
                        $scope.populateQueryEditorGrid(data);
                    }
                    $scope.dbdata.querycheck = data.querycheck;

                    //logger.logSuccess("Query Executed Successfully!");
                    $state.go('app.master.query.dbdata');
                } else {
                    logger.logError(data.message);
                }
            });
        }
    };

    $scope.populateQueryEditorGrid = function(sgListData) {

        /* console.log("sgListData")
         console.log(sgListData.lgllist)*/
        $scope.generateResultBean(sgListData.lgllist);
        var data = [];
        $("#queryEditorGrid").GridUnload();
        $("#queryEditorGrid").jqGrid({
            data : sgListData.lgllist,
            datatype : "local",
            multiboxonly : false,
            autowidth : true,
            height : '50%',
            rowNum : 10,
            rowList : [ 100, 200, 300 ],

            /* pager: pager_id,*/
            multiselect : false,
            loadonce : true,
            gridview : true,
            colNames : $scope.colNames,
            colModel : $scope.colModels,
            pager : "#queryEditorPage",
            viewrecords : true,
            ignoreCase : true,

            footerrow : true,
            loadComplete : function() {
            },

        }).jqGrid('setGridParam', {
            data : sgListData.lgllist
        }).trigger("reloadGrid");

    }

    $scope.colNames = [];
    $scope.colModels = [];
    $scope.generateResultBean = function(data) {
        $scope.colNames = [];
        $scope.colModels = [];
        if (data != null && data.length > 0) {
            $scope.colNames = Object.keys(data[0]);
            for ( var index in $scope.colNames) {
                var colObj = {
                    name : $scope.colNames[index],
                    index : $scope.colNames[index],
                    width : 80,
                    align : "left"
                }
                $scope.colModels.push(colObj);
            }
        }

    }

});

