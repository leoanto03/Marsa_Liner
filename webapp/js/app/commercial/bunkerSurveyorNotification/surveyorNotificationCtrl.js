app.controller('surveyorNotificationCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window, $state, sharedProperties, validationService, toaster,$controller,$stateParams) {
    $scope.supplierList = [];
    $scope.rowCollection = [];
    
    $scope.isAdd = false; 
    $scope.hideDownloadIcon= true;
    $scope.hideAddIcon=true;
    $scope.hideDownloadIcon = false;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    
    $scope.surveyorNotification={
            surveyorId:'',
            emailId :'',
            bunkerConf :'',
            vessel :''
    };
    
    $scope.getList = function() {
        var formCode=$('#form_code_id').val();
        $http.post('bunkerSurveyor/notification/list',formCode).success(function(response) {
            console.log(response)
            $scope.rowCollection=response.surveyorNotificationList;
        });
    }
    $scope.getList();

     $scope.arrangeSurveyor = function(obj){
         console.log(obj)
         if(obj.manageId != undefined && obj.manageId != ''){
             $http.post('bunkerSurveyor/notification/arrangeSurveyor',obj).success(function(response) {
                if(response.success){
                    logger.logSuccess('Surveyor Arranged');
                    obj.manageName=response.manageName;
                }else{
                    logger.logError('Surveyor not arranged');
                }
             });
         }else{
             logger.logError('Please select Surveyor');
         }
     }
     
     $scope.arrangeWithoutSurveyor = function(obj, index){
             
             $http.post('bunkerSurveyor/notification/arrangeWithoutSurveyor',obj).success(function(response) {
                if(response.success){
                    logger.logSuccess('Arranged without Surveyor');
                    $scope.rowCollection.splice(index, 1);
                }else{
                    logger.logError('Not arranged');
                }
             });

     } 
 
     $scope.resendMailForArrangedSurveyor= function(obj){
         if(obj.manageName != undefined && obj.manageName != ''){
             $http.post('bunkerSurveyor/notification/resendMailArrangedSurveyor',obj).success(function(response) {
                if(response.success){
                    logger.logSuccess('Surveyor Mail Resent Successfully..!');
                    obj.manageName=response.manageName;
                }else{
                    logger.logError('Surveyor not Resent');
                }
             });
         }else{
             logger.logError('Please select Surveyor');
         }
     }
     
     
    /* $scope.sendMailToMaster = function(obj){
         console.log(obj)
         if(obj.emailId != '' && obj.emailRemarks != ''){
             $http.post('bunkerSurveyor/notification/sendMailToMaster',obj).success(function(response) {
                if(response.success){
                    logger.logSuccess('Mail Sent Successfully');
                    obj.manageName=response.manageName;
                }else{
                    logger.logError('Mail not Sent');
                }
             });
         }else{
             logger.logError('Enter email id & Remarks...!');
         }
     }*/
     
     $scope.MailToMaster = function(obj) {
         if(obj.emailId != '' && obj.emailId != null){
             $scope.surveyorNotification.bunkerConf = obj.bunkerConf;
             $scope.surveyorNotification.emailId = obj.emailId;
             $scope.surveyorNotification.vessel = obj.vessel;
         ngDialog.open({
             scope : $scope,
             template : 'views/bunkerSurveyorNotification/sendMailToMasterTemplate',
             controller : $controller('sendMailToMaster', {
                 $stateParams :$stateParams,
                 $scope : $scope, 
                 $rootScope :$rootScope, 
                 $http:$http, 
                 $location:$location,
                 logger:logger, 
                 utilsService:utilsService, 
                 $state:$state, 
                 $window:$window
             }),
             showClose : false,
             closeByDocument : false,
             closeByEscape : false,
             preCloseCallback : $scope.getList
         });
 }
     }
     
     $scope.uploadFiles = function(bunkerConfNo){
         $rootScope.bunkerConfNo=bunkerConfNo;
         console.log(bunkerConfNo);
         ngDialog.close();
         ngDialog.open({
             template : 'surveyorfileUpModal',
             scope :$scope,
             bunkerConfNo: bunkerConfNo
         });
     }
     
         
     $rootScope.uploadFile = function(element){
         $scope.file = element.files[0];
         console.log($scope.file);
     }
     

         $rootScope.uploadSurveyorFiles = function() {
             debugger;
             console.log($rootScope.bunkerConfNo)
        ngDialog.close($rootScope.bunkerConfNo);
        var file = $scope.file;
        if (file == undefined) {
            logger.logError("Please select file ");
        }
        var fileExtension = file.name;
        var fName = [];
            var frmData=new FormData();
            frmData.append("file",file);  
            frmData.append("bcNo",$rootScope.bunkerConfNo);  
            var url = "bunkerSurveyor/notification/uploadfile";
            $.ajax({
                type : "POST",
                url : url,
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                    console.log(result);
                    if (result.success) {
                        logger.logSuccess("File Uploaded Successfully");
                    } else {
                        logger.logError("Fail to Upload");
                    }
                }
            });
    }
         
         $rootScope.closeThisDialog = function() {
             ngDialog.close();
          };
          
          
          $scope.downloadFiles = function(bunkerConfNo){
              console.log(bunkerConfNo);
              var frmData=new FormData();
              frmData.append("bcNo",bunkerConfNo);  
              var url = "bunkerSurveyor/notification/downloadfile";
              $.ajax({
                  type : "POST",
                  url : url,
                  data : frmData,
                  contentType : false,
                  processData : false,
                  success : function(result) {
                      if (result.success == true) {
                          logger.logSuccess("File Exported successfully!");
                          $('#exportXl').append('<a id="tbExcelExport" stype="display:block" href="/'+result.filePath+'" download="">dssfsvfzvzfvfvvvvvvvvvvvvvf</a>');
                          $("#tbExcelExport").bind('click', function() {
                           });
                           $('#tbExcelExport').simulateClick('click');
                      } else{
                          
                      logger.logError("Error Please Try Again");
                      }
                  }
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
          
          $scope.shwArranged = function(){
              $location.path('/commercial/bunkerratesurveyor/surveyorNotificationArgd');
          }
          
         

})


//surveyorNotificationArgdCtrl
app.controller('surveyorNotificationArgdCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window, $state, sharedProperties, validationService, toaster,$controller,$stateParams) {
    $scope.supplierList = [];
    $scope.rowCollection = [];
    
    $scope.isAdd = false; 
    $scope.hideDownloadIcon= true;
    $scope.hideAddIcon=true;
    $scope.hideDownloadIcon = false;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.isSearch = true;
    $scope.Search = true;
    $scope.disabled= false;
    
    $scope.surveyorNotification={
            surveyorId:'',
            emailId :'',
            bunkerConf :'',
            vessel :''
    };
    
    $scope.getList = function() {
        var formCode=$('#form_code_id').val();
        $http.post('bunkerSurveyor/notification/listArgd',formCode).success(function(response) {
            console.log(response)
            $scope.rowCollection=response.surveyorNotificationList;
        });
    }
    $scope.getList();

     $scope.arrangeSurveyor = function(obj){
         console.log(obj)
         if(obj.manageId != undefined && obj.manageId != ''){
             $http.post('bunkerSurveyor/notification/arrangeSurveyor',obj).success(function(response) {
                if(response.success){
                    logger.logSuccess('Surveyor Arranged');
                    obj.manageName=response.manageName;
                }else{
                    logger.logError('Surveyor not arranged');
                }
             });
         }else{
             logger.logError('Please select Surveyor');
         }
     }
 
     $scope.resendMailForArrangedSurveyor= function(obj){
         if(obj.manageName != undefined && obj.manageName != ''){
             $http.post('bunkerSurveyor/notification/resendMailArrangedSurveyor',obj).success(function(response) {
                if(response.success){
                    logger.logSuccess('Surveyor Mail Resent Successfully..!');
                    obj.manageName=response.manageName;
                }else{
                    logger.logError('Surveyor not Resent');
                }
             });
         }else{
             logger.logError('Please select Surveyor');
         }
     }
     
     
    /* $scope.sendMailToMaster = function(obj){
         console.log(obj)
         if(obj.emailId != '' && obj.emailRemarks != ''){
             $http.post('bunkerSurveyor/notification/sendMailToMaster',obj).success(function(response) {
                if(response.success){
                    logger.logSuccess('Mail Sent Successfully');
                    obj.manageName=response.manageName;
                }else{
                    logger.logError('Mail not Sent');
                }
             });
         }else{
             logger.logError('Enter email id & Remarks...!');
         }
     }*/
     
     $scope.MailToMaster = function(obj) {
         if(obj.emailId != '' && obj.emailId != null){
             $scope.surveyorNotification.bunkerConf = obj.bunkerConf;
             $scope.surveyorNotification.emailId = obj.emailId;
             $scope.surveyorNotification.vessel = obj.vessel;
         ngDialog.open({
             scope : $scope,
             template : 'views/bunkerSurveyorNotification/sendMailToMasterTemplate',
             controller : $controller('sendMailToMaster', {
                 $stateParams :$stateParams,
                 $scope : $scope, 
                 $rootScope :$rootScope, 
                 $http:$http, 
                 $location:$location,
                 logger:logger, 
                 utilsService:utilsService, 
                 $state:$state, 
                 $window:$window
             }),
             showClose : false,
             closeByDocument : false,
             closeByEscape : false,
             preCloseCallback : $scope.getList
         });
 }
     }
     
     $scope.uploadFiles = function(bunkerConfNo){
         $rootScope.bunkerConfNo=bunkerConfNo;
         console.log(bunkerConfNo);
         ngDialog.close();
         ngDialog.open({
             template : 'surveyorfileUpModal',
             scope :$scope,
             bunkerConfNo: bunkerConfNo
         });
     }
     
         
     $rootScope.uploadFile = function(element){
         $scope.file = element.files[0];
         console.log($scope.file);
     }
     

         $rootScope.uploadSurveyorFiles = function() {
             debugger;
             console.log($rootScope.bunkerConfNo)
        ngDialog.close($rootScope.bunkerConfNo);
        var file = $scope.file;
        if (file == undefined) {
            logger.logError("Please select file ");
        }
        var fileExtension = file.name;
        var fName = [];
            var frmData=new FormData();
            frmData.append("file",file);  
            frmData.append("bcNo",$rootScope.bunkerConfNo);  
            var url = "bunkerSurveyor/notification/uploadfile";
            $.ajax({
                type : "POST",
                url : url,
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                    console.log(result);
                    if (result.success) {
                        logger.logSuccess("File Uploaded Successfully");
                    } else {
                        logger.logError("Fail to Upload");
                    }
                }
            });
    }
         
         $rootScope.closeThisDialog = function() {
             ngDialog.close();
          };
          
          
          $scope.downloadFiles = function(bunkerConfNo){
              console.log(bunkerConfNo);
              var frmData=new FormData();
              frmData.append("bcNo",bunkerConfNo);  
              var url = "bunkerSurveyor/notification/downloadfile";
              $.ajax({
                  type : "POST",
                  url : url,
                  data : frmData,
                  contentType : false,
                  processData : false,
                  success : function(result) {
                      if (result.success == true) {
                          logger.logSuccess("File Exported successfully!");
                          $('#exportXl').append('<a id="tbExcelExport" stype="display:block" href="/'+result.filePath+'" download="">dssfsvfzvzfvfvvvvvvvvvvvvvf</a>');
                          $("#tbExcelExport").bind('click', function() {
                           });
                           $('#tbExcelExport').simulateClick('click');
                      } else{
                          
                      logger.logError("Error Please Try Again");
                      }
                  }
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
          
          $scope.cancelfrm = function(){
              $location.path('/commercial/bunkerratesurveyor/surveyorNotification');
          }

})

app.controller('sendMailToMaster', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    debugger;
    
        $scope.SurveyorNotificationBean = {
                emailId : '',
                bunkerConf : '',
                emailRemarks : '',
                emailNotes :'',
                vessel :''
        };
        
        $scope.SurveyorNotificationBean.emailId= $scope.surveyorNotification.emailId;
        $scope.SurveyorNotificationBean.bunkerConf= $scope.surveyorNotification.bunkerConf;
        $scope.SurveyorNotificationBean.vessel=$scope.surveyorNotification.vessel ;
        $scope.SurveyorNotificationBean.emailNotes= 'Please check if the surveyor is onboard prior to bunkering operation (for the initial soundings).'+
        '  Bunkering should not commence without surveyor onboard.'+
        ' Please send  72/48/24/12/6 hrs notice to the supplier and keep us in copy.';
        $scope.SurveyorNotificationBean.emailRemarks= 'For further assistance, Please contact PIC –  ';
 
        $scope.cancel = function() {
            ngDialog.close();    
        };
        
        
        $scope.sendMailToMaster = function(obj){
            console.log(obj)
            if(obj.emailId != '' && obj.emailRemarks != ''){
                $http.post('bunkerSurveyor/notification/sendMailToMaster',obj).success(function(response) {
                   if(response.success){
                       logger.logSuccess('Mail Sent Successfully');
                       obj.manageName=response.manageName;
                   }else{
                       logger.logError('Mail not Sent');
                   }
                });
            }else{
                logger.logError('Enter email id & Remarks...!');
            }
        }
      
});