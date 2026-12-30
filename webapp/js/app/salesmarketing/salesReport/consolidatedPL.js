'use strict';
app.controller('consolidatedPLCtrl', function($templateCache,$timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {

    $scope.trialBalance = {
           
                monthList:[],
                yearList:[]
            
    };

    $scope.formreset = function() {
        $scope.trialBalance = {};
    };

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.subGroupList = [];
    $scope.monthList = [];
    $scope.yearList = [];
    
    $("#month").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#year").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    
    
    
    $scope.getDropDownList = function() {
       
        
        $http.get('app/consolidatePL/dropDown').success(function(datas) {
            debugger;           
            $scope.monthList = datas.monthList;
            $scope.yearList = datas.yearList;
            
            $timeout(function() {
                $('#month').multiselect('deselectAll', false);
                $('#month').multiselect('updateButtonText');
                $("#month").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#year').multiselect('deselectAll', false);
                $('#year').multiselect('updateButtonText');
                $("#year").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });
        
    };
    
    
    
    $scope.getDropDownList();
    
    
    
    $scope.exportPLExcel = function(){
      
        $http.post('app/consolidatePL/exportExcel',$scope.trialBalance).success(function(data) {
            if(data){
                debugger;
                $("#PLExport").bind('click', function() {
                });
                $('#PLExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logSuccess("Failed to export");
            }
            }).error(function(datas) {
        });
    }
    
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
  
    
    
});


