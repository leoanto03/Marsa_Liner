'use strict';
app.controller('charterHireMasterController', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window,ngDialog,$filter) {

    $scope.rowCollection=[];
  $scope.itemsByPage = 150;
    
   // $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.searchObject = {
            offHireDate : '',
            onHireDate : ''
    };
    $('#offHireDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#onHireDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $scope.add=function(){
        $state.go('app.operations.voyage.charterhiremasteradd');
    }
    
    $scope.openExcelExportModal = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'charterExcelExport',
                scope : $scope
            });
        }

    }
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
    };
    
    $scope.getCharterhireList = function() {
        
        $http.get('app/charterHireMaster/list').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lvaCharterHireHDRBeans)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lvaCharterHireHDRBeans);
           } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

   $scope.getCharterhireList();
   
    
   $scope.editCharterHireRow = function(charterHireCode,eStatus) {
       /*if(eStatus=='A'){
           logger.logError("Edit operation is restricted,Since one of Voyage closed date this vessel  fall between the Charter hire date");
       }else{*/
           $location.path('/operations/voyage/charterHireMasterEdit/' + charterHireCode);    
      /* }*/
       
       
   }
   
 
   
   /**
    * Delete Row
    */
   $scope.deleteRow = function(charterHireCode, index,eStatus) {
  if(eStatus=='A'){
      logger.logError("Delete operation is restricted,Since one of Voyage closed date this vessel fall between the Charter hire date");
       }else{
       ngDialog.openConfirm().then(function() {
           var myURL = 'app/charterHireMaster/delete';
           $http({
               method : 'post',
               url : myURL,
               data : charterHireCode,
           }).success(function(data) {
               if (data == true) {
                   var tableData = $scope.rowCollection;
                   $scope.rowCollection.splice(index, 1);
                   logger.logSuccess("Deleted successfully");
                   $state.reload();
               } else {
                   logger.logError("Error in deleting Charter Hire!");
               }
           }).error(function(data) {
               logger.logSuccess("Error in Delete!");
           });
       });
       }
   };
   
   //view functionality
   $scope.view = function(charterHireCode) {
       $location.path('/operations/voyage/charterHireMasterView/' + charterHireCode);
       
   }
   

   $scope.excelexport=function(){
         
         if ($scope.searchObject.onHireDate != null && $scope.searchObject.onHireDate != undefined && $scope.searchObject.onHireDate != '') {
             $scope.searchObject.onHireDate = $filter('date')($scope.searchObject.onHireDate, 'dd/MM/yyyy');
         }
         if ($scope.searchObject.offHireDate != null && $scope.searchObject.offHireDate != undefined && $scope.searchObject.offHireDate != '') {
             $scope.searchObject.offHireDate = $filter('date')($scope.searchObject.offHireDate, 'dd/MM/yyyy');
         }
        
         $http.post('app/charterHireMaster/excelexport', $scope.searchObject).success(function(data) {
             $('#exportXl').remove();
             $scope.filename = "ExcelCharterHireReport.xls";
             $('.excel').append('<div id="exportXl"></div>');
                     var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                 
                    $('#exportXl').append(file);
                    $("#tbExcelExport").bind('click', function() {
                    });
                    $('#tbExcelExport').simulateClick('click');
            
         }).error(function(data) {
             logger.logError("Error Please Try Again");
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
