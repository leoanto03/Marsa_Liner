'use strict';
app.controller('monthEndReportUploadCtrl', function($scope, $rootScope, $http, $location, logger,ngDialog,$injector,$timeout, 
        utilsService,$state,sharedProperties,$window) {
    
  $scope.fileDownload = function() {

      $("#fileExport").bind('click', function() {
      });
      $("#fileExport").simulateClick1('click');

  }
  $.fn.simulateClick1 = function() {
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
  
  //upload profile
  
  
  $scope.uploadFile = function(element) {
      $scope.excelfile = element.files[0];
      var excelfile = $scope.excelfile;
  }
  $scope.itemsByPage = 150;
  $scope.vesselCode = '';
  $scope.templateId = 'monthEndReportTemp1Id';
  $scope.errList = [];
  $scope.importMonthEndReport = function(uploadOffhire) {
      $scope.errList = [];
      $('#errId').append('');
      var excelfile = $scope.excelfile;
      var fileExtension = excelfile.name;
      fileExtension = fileExtension.substring(0, fileExtension.indexOf("."));
      var frmData = new FormData();
      frmData.append("file", excelfile);
      frmData.append("fileName",fileExtension );
      frmData.append("vesselCode",$scope.vesselCode );
      $.ajax({
          type : "POST",
          url : "app/monthendreport/importFile",
          data : frmData,
          contentType : false,
          processData : false,
          success : function(result) {
              if (result.success==true) {
                  $scope.getMonthEndReportList();
                  logger.logSuccess("File Uploaded Successfully");
              } else {
                  $scope.errList = result.errorList;
                  ngDialog.open({
                      template : 'monthEndReportErrSummary',
                      scope :$scope,
                      controller:  ['$scope', function($scope) {
                          console.log($scope.errList)
                           $scope.errHtml = "<h3 class='text-center'>Can't import excel data.The error summary as follows..</h3><br>" ;
                          for(var index in $scope.errList){
                              $scope.errHtml += "<div class='toast-message'> "+$scope.errList[index]+"</div>";
                          }
                      }]
                  }); 
                  
                 // logger.logError("File is not Uploaded Successfully");
              }
          }
      });
  };
  
  
  $http.post('app/monthendreport/vesselList').success(function(rb) {
      $scope.vesselList = rb.vesselList;
  }).error(function(data) {
      //logger.logError("Error Please Try Again");
  });
  $scope.hdrList = [];
  $scope.getMonthEndReportList = function(){
      $http.post('app/monthendreport/monthEndReportList', $scope.vesselCode).success(function(rb) {
          $scope.templateId = rb.templateId;
          $scope.rowCollection = rb.monthEndReportDtlList;
      }).error(function(data) {
          //logger.logError("Error Please Try Again");
      });
  };
  
  $scope.$watch('vesselCode',function(newValue, oldValue){
      if(newValue != undefined && newValue!= ''){
          $scope.getMonthEndReportList();
      }
  });
  $scope.deleteRow = function(monthEndReportDtlId, index) {
      ngDialog.openConfirm().then(function() {
          var url = 'app/monthendreport/delete';
          $http.post(url, monthEndReportDtlId).success(function(data) {
              if (data.success == true) {
                  $scope.getMonthEndReportList();
                  logger.logSuccess("Month End Report Detail deleted successfully");
              } else {
                  logger.logError("You Can't Delete this Record, Related Data Exist");
              }
          }).error(function(data) {
              logger.logGeneric(data.message, data.type);
              // logger.logSuccess("Error in Delete Vessel Master!");
          });
      }, function(reason) {
          console.log('Modal promise rejected. Reason: ', reason);
      });

  };
});

