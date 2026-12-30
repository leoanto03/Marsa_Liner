'use strict';

app.controller('queryListCtrl', function($scope,toaster, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.isDelete = true;
    
    $scope.numPages = 0
    $scope.isEdit=false;
   

    $scope.queryEditor = {
            querycheck : '',
        
    }
 

    
    $scope.save = function() {

            var SaveData = $scope.queryEditor;
            var myURL = 'app/country/queryAdd';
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
              if(data.success == true){
                  
                  $scope.rowCollection = data.lgllist;
                  jQuery('#queryEditorGrid').jqGrid('clearGridData').jqGrid('setGridParam', {data:  data.lgllist, datatype: 'json'}).trigger('reloadGrid');//    $scope.populateGeneralLedgerGrid1(data);
                  $scope.populateQueryEditorGrid(data);
                  logger.logSuccess("Query Executed Successfully!");
                  $state.go('app.master.query.queryeditor');
              }
              else{
                  logger.logError("Errror!");
              }
            });
             
    };
    
    
    $scope.populateQueryEditorGrid = function(sgListData){
        
        
       /* console.log("sgListData")
        console.log(sgListData.lgllist)*/
        $scope.generateResultBean(sgListData.lgllist);
        var data=[];
        $("#queryEditorGrid").GridUnload();
        $("#queryEditorGrid").jqGrid({
            data: sgListData.lgllist,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '50%',
            rowNum: 10,
            rowList: [100,200,300],
      
           /* pager: pager_id,*/
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : $scope.colNames,
           colModel: $scope.colModels,
            pager: "#queryEditorPage",
            viewrecords: true,
            ignoreCase: true,
           
            footerrow: true,
            loadComplete: function () {
                },
             
        
        }).jqGrid('setGridParam', { data : sgListData.lgllist }).trigger("reloadGrid");
     
   
    }
    
    
    
    $scope.colNames = [];
    $scope.colModels = [];
    $scope.generateResultBean = function(data){
        $scope.colNames = [];
        $scope.colModels = [];
        if(data != null && data.length > 0){
            $scope.colNames = Object.keys(data[0]);
            for(var index in $scope.colNames){
                var colObj = {
                    name: $scope.colNames[index],
                    index: $scope.colNames[index],
                    width: 80,
                    align: "left"
                }
                $scope.colModels.push(colObj);
            }
        }
        
    
    }
 

});


