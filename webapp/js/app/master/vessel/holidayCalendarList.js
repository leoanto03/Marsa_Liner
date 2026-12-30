'use strict';
app.controller('holidayCalendarListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {

    $scope.displayCollection=[];
    $scope.rowCollection=[];
    $scope.showEmptyLabel=false;
    $scope.selection = [];
    
     
    
    $scope.viewCalendar = function(){
        $location.url('/operations/holidaycalendarView');
       // $state.go('app.operations.holidaycalendar.view');
    }
    
    $scope.getList=function(){
        var url='holidayCalender/list';
        $scope.rowCollection=[];
        $http.get(url).success(function(data)
                {
                   $scope.rowCollection = $scope.rowCollection.concat(data.lBunkerRequest);
                    sharedProperties.setObject($scope.emptyObject);
                   $scope.showEmptyLabel=$scope.rowCollection.length==0?true:false;
                   console.log($scope.showEmptyLabel);
                }).error(function(data){
                    
                    logger.logError("Please Try Again");
                });
        
        
    }
    
    $scope.getList();
   
    $scope.add=function(){
        
        $state.go('app.operations.holidaycalendar.add');
        
    }
    
    
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
    }
  $scope.fileUpload=function(){ 
            ngDialog.open({
                template : 'fileModal',
                scope :$scope
            });
         
        
    };
      $rootScope.uploadHolidayDetails =function(){
         ngDialog.close();
         var excelfile=$scope.excelfile;
         var fileExtension= excelfile.name;
         var fName=[];
         fName=fileExtension.split(".");
   
                 var frmData=new FormData();
                 frmData.append("file",excelfile); 
                 $.ajax({
                     type : "POST",
                     url : "holidayCalender/uploadHolidayDetails",
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         if(result.success){  
                             if(result.message == "File Uploaded successfully"){
                                   logger.logSuccess(result.message);
                                   $scope.getList();
                               }else{
                                   logger.logError(result.message);
                               }  
                           }else{
                             logger.logError(result.message);    
                         }
                         
                         }
                    
                 });
           
             
         
     }
         $rootScope.closeFileDialog = function() {
        ngDialog.close();
     };
 
 
 
    
    $scope.editBunker= function(objItem) {            
        sharedProperties.setObject(objItem);
        $state.go('app.operations.holidaycalendar.add');
   } 
    
    $scope.deleteRow = function(holidayId, index) {
       
        
        ngDialog.openConfirm().then(function() {
            var myURL = 'holidayCalender/delete';
            $http({
                method : 'post',
                url : myURL,
                data : holidayId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Holiday Detail deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Holiday Detail!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Deleting Holiday Detail!");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
        
        
    }
    
    
  

    $scope.toggleSelection = function(bunkerId) {
      var idx = $scope.selection.indexOf(bunkerId);
    
      if (idx > -1) {
        $scope.selection.splice(idx, 1);
      }

      else {
        $scope.selection.push(bunkerId);
      }
    };
    
   
});