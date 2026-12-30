'use strict';
app.controller('monthEndReportEntryCtrl', function($scope, $rootScope, $http, $location, logger,ngDialog,$injector,$timeout, 
        utilsService,$state,sharedProperties,$window,validationService) {
    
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
  
  

  $scope.add=function(){
      
      $state.go('app.operations.report.monthEndReportEntryAdd');
  }
  
  var n = new Date().getFullYear();
    for(var i=2015;i<=n;i++){
        var tmp={
			id:i.substring(2),
			text:i
		};
        $scope.finYearList.push(tmp);
    }
//  $scope.finYearList = [ {"id" : "22","text" : "2022"},{"id" : "21","text" : "2021"},{"id" : "20","text" : "2020"},{"id" : "19","text" : "2019"},{"id" : "18","text" : "2018"},{"id" : "17","text" : "2017"},{"id" : "16","text" : "2016"},{"id" : "15","text" : "2015"},{"id" : "14","text" : "2014"},
//                         {"id" : "13","text" : "2013"}];
  
  $scope.finMonthList = [ {"id" : "JAN","text" : "JANUARY"},{"id" : "FEB","text" : "FEBRUARY"},{"id" : "MAR","text" : "MARCH"},
                         {"id" : "APR","text" : "APRIL"},{"id" : "MAY","text" : "MAY"},{"id" : "JUN","text" : "JUNE"},
                         {"id" : "JUL","text" : "JULY"}, {"id" : "AUG","text" : "AUGUST"}, {"id" : "SEP","text" : "SEPTEMBER"}, 
                         {"id" : "OCT","text" : "OCTOBER"}, {"id" : "NOV","text" : "NOVEMBER"}, {"id" : "DEC","text" : "DECEMBER"}];

  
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
                  
              }
          }
      });
  };
  
  
  $http.post('app/monthendreport/allvesselList').success(function(rb) {
      $scope.vesselList = rb.vesselList;
      $scope.vesselCode=$scope.vesselList[0].id;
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
  
  
    $scope.editRow=function(monthEndReportDtlId){
        $state.go('app.operations.report.monthEndReportEntryEdit',{'monthEndReportDtlId':monthEndReportDtlId})
    }
  
});


app.controller('monthEndReportEntryAddCtrl', function($scope, $rootScope,$stateParams, $http, $location, logger,ngDialog,$injector,$timeout, 
        utilsService,$state,sharedProperties,$window,validationService) {
    
    var monthEndReportDtlId=$stateParams.monthEndReportDtlId;
    $scope.isEdit=false;
    $scope.templateId = 'monthEndReportTemp1Id';
    $scope.finYearList=[];
    var n = new Date().getFullYear();
    for(var i=2015;i<=n+3;i++){
        var tmp={
			id:i.toString().substring(2),
			text:i.toString()
		};
        $scope.finYearList.push(tmp);
    }
//  $scope.finYearList = [ {"id" : "22","text" : "2022"},{"id" : "21","text" : "2021"},{"id" : "20","text" : "2020"},{"id" : "19","text" : "2019"},{"id" : "18","text" : "2018"},{"id" : "17","text" : "2017"},{"id" : "16","text" : "2016"},{"id" : "15","text" : "2015"},{"id" : "14","text" : "2014"},
//                         {"id" : "13","text" : "2013"}];
  
  $scope.finMonthList = [ {"id" : "JAN","text" : "JANUARY"},{"id" : "FEB","text" : "FEBRUARY"},{"id" : "MAR","text" : "MARCH"},
                         {"id" : "APR","text" : "APRIL"},{"id" : "MAY","text" : "MAY"},{"id" : "JUN","text" : "JUNE"},
                         {"id" : "JUL","text" : "JULY"}, {"id" : "AUG","text" : "AUGUST"}, {"id" : "SEP","text" : "SEPTEMBER"}, 
                         {"id" : "OCT","text" : "OCTOBER"}, {"id" : "NOV","text" : "NOVEMBER"}, {"id" : "DEC","text" : "DECEMBER"}];

  if(monthEndReportDtlId == null || monthEndReportDtlId == "" || monthEndReportDtlId == undefined){
  $http.post('app/monthendreport/allvesselList').success(function(rb) {
      debugger
      $scope.vesselList = rb.vesselList;
  }).error(function(data) {
      //logger.logError("Error Please Try Again");
  });
  }
  
  $scope.hdrList = [];
  
  $scope.$watchCollection('[monthendreport.passageHrs, monthendreport.passageFuel]', function(newVal,oldVal) {
    if($scope.monthendreport.passageHrs != "" && $scope.monthendreport.passageHrs != null && $scope.monthendreport.passageHrs != 0 &&
        $scope.monthendreport.passageFuel != "" && $scope.monthendreport.passageFuel != null && $scope.monthendreport.passageFuel != 0   ){
        $scope. monthendreport.passageRate=parseFloat($scope.monthendreport.passageFuel)/parseFloat($scope.monthendreport.passageHrs);
    }
    else{
        $scope. monthendreport.passageRate=0;
    }
  });
  
  $scope.$watchCollection('[monthendreport.manoeveringHrs, monthendreport.manoeveringFuel]', function(newVal,oldVal) {
      if($scope.monthendreport.manoeveringHrs != "" && $scope.monthendreport.manoeveringHrs != null && $scope.monthendreport.manoeveringHrs != 0 &&
          $scope.monthendreport.manoeveringFuel != "" && $scope.monthendreport.manoeveringFuel != null  && $scope.monthendreport.manoeveringFuel != 0   ){
          $scope. monthendreport.manoeveringRate=parseFloat($scope.monthendreport.manoeveringFuel)/parseFloat($scope.monthendreport.manoeveringHrs);
      }
      else{
          $scope. monthendreport.manoeveringRate=0;
      }
    });
  
  
  $scope.$watchCollection('[monthendreport.loLukoilNavigo6soUsed,monthendreport.manoeveringHrs,monthendreport.passageHrs]', function(newVal,oldVal) {
      if($scope.monthendreport.loLukoilNavigo6soUsed != "" && $scope.monthendreport.loLukoilNavigo6soUsed != null && $scope.monthendreport.loLukoilNavigo6soUsed != 0 &&
          ($scope.monthendreport.manoeveringHrs != "" && $scope.monthendreport.manoeveringHrs ||
          $scope.monthendreport.passageHrs != "" && $scope.monthendreport.passageHrs != null )){
          if($scope.monthendreport.manoeveringHrs == "" || $scope.monthendreport.manoeveringHrs == null || $scope.monthendreport.manoeveringHrs == "" && $scope.monthendreport.manoeveringHrs == undefined && $scope.monthendreport.manoeveringHrs == 0){
              $scope.monthendreport.manoeveringHrs=0;
          }
          if($scope.monthendreport.passageHrs == "" || $scope.monthendreport.passageHrs == null || $scope.monthendreport.passageHrs == "" && $scope.monthendreport.passageHrs == undefined && $scope.monthendreport.passageHrs == 0){
              $scope.monthendreport.passageHrs=0;
          }
          
          var sum=parseFloat($scope.monthendreport.passageHrs) +parseFloat($scope.monthendreport.manoeveringHrs);
          if(sum != 0){
          $scope.monthendreport.loLukoilNavigo6soRate=parseFloat($scope.monthendreport.loLukoilNavigo6soUsed) / sum;
          }
          else{
              $scope.monthendreport.loLukoilNavigo6soRate=0;
          }
      }
      else{
          $scope.monthendreport.loLukoilNavigo6soRate=0;
      }
    });
  
  
  /*$scope.onload  =function(){ 
      var ele = document.querySelectorAll('.number-only')[0];
      ele.onkeypress = function(e) {
         if(isNaN(this.value+""+String.fromCharCode(e.charCode)))
            return false;
      }
      ele.onpaste = function(e){
         e.preventDefault();
      }
    }   
  $scope.onload ();*/
  $scope.$watchCollection('[monthendreport.loLukoilNavigo70MclUsed,monthendreport.manoeveringHrs,monthendreport.passageHrs]', function(newVal,oldVal) {
      if($scope.monthendreport.loLukoilNavigo70MclUsed != "" && $scope.monthendreport.loLukoilNavigo70MclUsed != null && $scope.monthendreport.loLukoilNavigo70MclUsed != 0 &&
          ($scope.monthendreport.manoeveringHrs != "" && $scope.monthendreport.manoeveringHrs ||
          $scope.monthendreport.passageHrs != "" && $scope.monthendreport.passageHrs != null )){
          if($scope.monthendreport.manoeveringHrs == "" || $scope.monthendreport.manoeveringHrs == null || $scope.monthendreport.manoeveringHrs == "" && $scope.monthendreport.manoeveringHrs == undefined && $scope.monthendreport.manoeveringHrs == 0){
              $scope.monthendreport.manoeveringHrs=0;
          }
          if($scope.monthendreport.passageHrs == "" || $scope.monthendreport.passageHrs == null || $scope.monthendreport.passageHrs == "" && $scope.monthendreport.passageHrs == undefined && $scope.monthendreport.passageHrs == 0){
              $scope.monthendreport.passageHrs=0;
          }
      
          var sum=parseFloat($scope.monthendreport.passageHrs) +parseFloat($scope.monthendreport.manoeveringHrs);
          if(sum !=0){
          $scope.monthendreport.loLukoilNavigo70MclRate=parseFloat($scope.monthendreport.loLukoilNavigo70MclUsed) / sum;
          }
          else{
              $scope.monthendreport.loLukoilNavigo70MclRate=0;
          }
      }
      else{
          $scope.monthendreport.loLukoilNavigo70MclRate=0;
      }
    });
  
  $scope.$watchCollection('[monthendreport.loNavigoTpeo3030Used, monthendreport.loNavigoTpeo3030Rcvd,monthendreport.loNavigoTpeo3030Rob ,monthendreport.aeRHours]', function(newVal,oldVal) {
      if($scope.monthendreport.loNavigoTpeo3030Used != "" && $scope.monthendreport.loNavigoTpeo3030Used != null && $scope.monthendreport.loNavigoTpeo3030Used != 0 &&
          $scope.monthendreport.aeRHours != "" && $scope.monthendreport.aeRHours  != null && $scope.monthendreport.aeRHours!=undefined && $scope.monthendreport.aeRHours !=0){
          $scope.monthendreport.loNavigoTpeo3030Rate=parseFloat($scope.monthendreport.loNavigoTpeo3030Used) / parseFloat($scope.monthendreport.aeRHours);
      }
      else{
          $scope.monthendreport.loNavigoTpeo3030Rate=0;
      }
    });
  
  
  $scope.$watchCollection('[monthendreport.distance, monthendreport.passageHrs]', function(newVal,oldVal) {
      if($scope.monthendreport.distance != "" && $scope.monthendreport.distance != null && $scope.monthendreport.distance != 0
                    &&  $scope.monthendreport.passageHrs != "" && $scope.monthendreport.passageHrs != null && $scope.monthendreport.passageHrs != 0){
          
          $scope.monthendreport.speed=parseFloat($scope.monthendreport.distance) / parseFloat($scope.monthendreport.passageHrs);
      }
      else{
          $scope.monthendreport.speed=0;
      }
    });
  
  
  
  $scope.getMonthEndReportList = function(value){
      $http.post('app/monthendreport/monthEndReportList', value.id).success(function(rb) {
          $scope.templateId = rb.templateId;
      }).error(function(data) {
          //logger.logError("Error Please Try Again");
      });
  };
  
  $scope.getMonthEndReportList1 = function(value){
      $http.post('app/monthendreport/monthEndReportList', value).success(function(rb) {
          $scope.templateId = rb.templateId;
      }).error(function(data) {
          //logger.logError("Error Please Try Again");
      });
  };
  
  $scope.$watch('vesselCode',function(newValue, oldValue){
      if(newValue != undefined && newValue!= ''){
          $scope.getMonthEndReportList(newValue);
      }
  });
  
  $scope.savemonthendreport = function(monthendreport,temp,monthendreportform){
      var k=0;
      
      if(temp != null || temp != undefined){
      if(temp.year == null ||  temp.year == ''){
          logger.logError("Please Select Year");
          k++;
      }
      if(monthendreport.month == null ||  monthendreport.month == ''){
          logger.logError("Please Select Month");
          k++;
      }
      if(monthendreport.vesselCode == null ||  monthendreport.vesselCode == ''){
          logger.logError("Please Select Vessel");
          k++;
      }
      }
      else{
          logger.logError("Please Select Year");
      }
      if(k==0){
          if (new validationService().checkFormValidity($scope.monthendreportform)) {
      monthendreport.month=monthendreport.month +"-"+temp.year;
      $http.post('app/monthendreport/savemonthendreport', monthendreport).success(function(rb) {
           if(rb.success){
          logger.logSuccess("SuccessFully Added!");
          $state.go('app.operations.report.monthEndReportEntryList');
           }
           else{
               logger.logError(rb.message);
               monthendreport.month='';
           }
      }).error(function(data) {
          //logger.logError("Error Please Try Again");
      });
      }
          else {
              toaster
                      .pop(
                              'error',
                              "Please fill the required fields",
                              logger
                                      .getErrorHtmlNew($scope.monthendreportform.$validationSummary),
                              555000, 'trustedHtml');
          }
      }
  };
  
/*  $scope.onload =function(){ 
      var ele = document.querySelectorAll('.number-only')[0];
      ele.onkeypress = function(e) {
         if(isNaN(this.value+""+String.fromCharCode(e.charCode)))
            return false;
      }
      ele.onpaste = function(e){
         e.preventDefault();
      }
    }
  $scope.onload ();*/
  
  $scope.temp={
          year : ''
  }
  if(monthEndReportDtlId != null && monthEndReportDtlId != '' && monthEndReportDtlId != undefined){
      debugger;
      $http.get('app/monthendreport/getmonthEndReportDtlsEdit?monthEndReportDtlId='+monthEndReportDtlId).success(function(data) {
       $scope.monthendreport=data.monthEndReportDtlList[0];
       $scope.vesselList = data.vesselList;
       $scope.isEdit=true;
       var str = $scope.monthendreport.month;
       var arr = str.split("-");
       $scope.monthendreport.month=arr[0];
       $scope.temp.year=arr[1];
       $scope.getMonthEndReportList1($scope.monthendreport.vesselCode);
      })
  }
  $scope.cancel = function(){
      $state.go('app.operations.report.monthEndReportEntryList');
  }
  $scope.updatemonthendreport = function(monthendreport,temp,monthendreportform){
      var k=0;
      if(temp != null || temp != undefined){
          if(temp.year == null ||  temp.year == ''){
              logger.logError("Please Select Year");
              k++;
          }
          if(monthendreport.month == null ||  monthendreport.month == ''){
              logger.logError("Please Select Month");
              k++; 
          }
          if(monthendreport.vesselCode == null ||  monthendreport.vesselCode == ''){
              logger.logError("Please Select Vessel");
              k++;
          }
          }
          else{
              logger.logError("Please Select Year");
          }
      debugger;
      if(k==0){
          if (new validationService().checkFormValidity($scope.monthendreportform)) {
      monthendreport.month=monthendreport.month +"-"+temp.year;
      $http.post('app/monthendreport/updatemonthendreport', monthendreport).success(function(rb) {
          if(rb.success){
          logger.logSuccess("SuccessFully Updated!");
          $state.go('app.operations.report.monthEndReportEntryList');
          }
          else{
              logger.logError(rb.message);
              monthendreport.month='';
          }
      }).error(function(data) {
          //logger.logError("Error Please Try Again");
      });
     
          }
          else {
              toaster
                      .pop(
                              'error',
                              "Please fill the required fields",
                              logger
                                      .getErrorHtmlNew($scope.monthendreportform.$validationSummary),
                              555000, 'trustedHtml');
          }
      
      
      }
  };
  
});

