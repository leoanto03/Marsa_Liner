
app.controller('competitorPerformanceCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,toaster) {

    $scope.pageCounters = [ 12, 13, 14, 15, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    
    
 /*   $('#mnthYear').datetimepicker({
            format: "MMMM-YYYY",
            viewMode: "months", 
              
    })*/
    
    $scope.competitorPerformance={
        mnthYears : '',
        pol : '',
        pod : '',
        mlo : '',
        slot : '',
        voyage :'',
        fromMonth :'',
        toMonth :'',
        fromYear :'',
        toYear :''
    }
    
    
                           
      //Get Year
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.finYearList=$scope.getYearList();
    
    $scope.finMonthList = [ {"id" : "01","text" : "JANUARY"},{"id" : "02","text" : "FEBRUARY"},{"id" : "03","text" : "MARCH"},
                           {"id" : "04","text" : "APRIL"},{"id" : "05","text" : "MAY"},{"id" : "06","text" : "JUNE"},
                           {"id" : "07","text" : "JULY"}, {"id" : "08","text" : "AUGUST"}, {"id" : "09","text" : "SEPTEMBER"}, 
                           {"id" : "10","text" : "OCTOBER"}, {"id" : "11","text" : "NOVEMBER"}, {"id" : "12","text" : "DECEMBER"}];

    $scope.getList = function() {
        var url = 'app/competitorPerformanceCtrl/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lCompetitorPerformanceBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCompetitorPerformanceBean);
                console.log(data.lCompetitorPerformanceBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

    /** ********Add,Edit and Delete******** */

    $scope.refresh = function() {
        $scope.getList();
    };
    
    
    $scope.deleteRow = function(mmrId, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/competitorPerformanceCtrl/delete';
            $http({
                url : myURL,
                data : mmrId,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.mmrId == mmrId) {
                            $scope.rowCollection.splice(idx, 1);
                        }

                    });

                    logger.logSuccess("Record Deleted Successfully");
                } else {
                    logger.logError("Error in Delete !");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete !");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };  
    
    
    $scope.deleteRecords = function(competitorPerformance) {
        console.log($scope.competitorPerformance);
        if($scope.competitorPerformance.fromYear=="" &&   $scope.competitorPerformance.fromYear != null && $scope.competitorPerformance.fromYear !== undefined)   
            logger.logError("Please select From Year!");
        else if($scope.competitorPerformance.fromMonth=="" &&   $scope.competitorPerformance.fromMonth != null && $scope.competitorPerformance.fromMonth !== undefined)  
            logger.logError("Please select From Month!");
        else if($scope.competitorPerformance.toYear=="" &&   $scope.competitorPerformance.toYear != null && $scope.competitorPerformance.toYear !== undefined)   
            logger.logError("Please select To Year!");
        else if($scope.competitorPerformance.toMonth=="" &&   $scope.competitorPerformance.toMonth != null && $scope.competitorPerformance.toMonth !== undefined)  
            logger.logError("Please select To Month!");
        else if ($scope.competitorPerformance.pol ==  "") 
            logger.logError("Please select Pol!");
        else if ($scope.competitorPerformance.pod ==  "") 
            logger.logError("Please select Pod!");
       else{   

           $http.post('app/competitorPerformanceCtrl/bulkDelete', $scope.competitorPerformance).success(function(result) {
               console.log(result);
               if(result) {
                   logger.logSuccess("Record Deleted Successfully!");
                 $state.reload();
               } else {
                   logger.logError("Error in Delete !");
               }
           }).error(function(result) {
               console.log("data" + result);
           });
        }
    };  
    

    
    
    $scope.polList = [];
    $scope.podList = [];
    $scope.mloList = [];
    $scope.slotList = [];
    $scope.voyageList = [];
    $scope.getDropdownvalue = function() {

        $http.get('app/competitorPerformanceCtrl/getPort').success(function(port){
            console.log(port);
           $scope.polList = port.polList;
          $scope.podList = port.polList;
          $scope.mloList = port.mloList;
          $scope.slotList =port.slotList;
          $scope.voyageList=port.voyageList;
         });
        
    }
    
    
    $scope.fileparam ='';
    $scope.openFileModal=function(param){
        ngDialog.close();
        $scope.fileparam =param;
        ngDialog.open({
            template : 'fileupload',
            scope :$scope
        });
    };
    
//    $rootScope.uploadCompetitorFile = function(element){
//       // alert($scope.fileparam);
//        $scope.excelfile = element.files[0];
//        console.log($scope.excelfile);
//    }
    
    $scope.downloadFile=function(){
        
        if($scope.fileparam == 0){
        $("#tbPdfExport").bind('click', function() {
        });
        $('#tbPdfExport').simulateClick('click');
        }
        
        else if($scope.fileparam == 1){
            $("#tbPdfExport1").bind('click', function() {
            });
            $('#tbPdfExport1').simulateClick('click');
            }
        
        else if($scope.fileparam == 2){
            $("#tbPdfExport2").bind('click', function() {
            });
            $('#tbPdfExport2').simulateClick('click');
            }
        
        else if($scope.fileparam == 3){
            $("#tbPdfExport3").bind('click', function() {
            });
            $('#tbPdfExport3').simulateClick('click');
            }
        else if($scope.fileparam == 4){
            $("#tbPdfExport4").bind('click', function() {
            });
            $('#tbPdfExport4').simulateClick('click');
            }
        else if($scope.fileparam == 5){
            $("#tbPdfExport5").bind('click', function() {
            });
            $('#tbPdfExport5').simulateClick('click');
            }
        else if($scope.fileparam == 6){
            $("#tbPdfExport6").bind('click', function() {
            });
            $('#tbPdfExport6').simulateClick('click');
            }
        else if($scope.fileparam == 7){
            $("#tbPdfExport7").bind('click', function() {
            });
            $('#tbPdfExport7').simulateClick('click');
            }
        else if($scope.fileparam == 8){
            $("#tbPdfExport8").bind('click', function() {
            });
            $('#tbPdfExport8').simulateClick('click');
            }
        else if($scope.fileparam == 9){
            $("#tbPdfExport9").bind('click', function() {
            });
            $('#tbPdfExport9').simulateClick('click');
            }
        else if($scope.fileparam == 10){
            $("#tbPdfExport10").bind('click', function() {
            });
            $('#tbPdfExport10').simulateClick('click');
            }
        else if($scope.fileparam == 11){
            $("#tbPdfExport11").bind('click', function() {
            });
            $('#tbPdfExport11').simulateClick('click');
            }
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
    
    $scope.hideAddIcon= true;
    $scope.hideEditIcon= true;
    $scope.getDropdownvalue();
    
    $rootScope.uploadCompetitorFile = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    $rootScope.uploadCompetitorFileUpload =function(){
        console.log($scope.competitorPerformance);
        var values = {
                'fromMonth' : $scope.competitorPerformance.fromMonth,
                'fromYear' : $scope.competitorPerformance.fromYear,
                'pol' : $scope.competitorPerformance.pol,
                'pod' : $scope.competitorPerformance.pod,
                
        };
        console.log("values :" +values);
        
        ngDialog.close();
        var excelfile=$scope.excelfile;
        if(excelfile == undefined){
            logger.logError("Please select file ");
        }
        var fileExtension= excelfile.name;
        var fName=[];
        fName=fileExtension.split(".");
        
        if($scope.fileparam != 7 && $scope.fileparam != 5  && $scope.fileparam != 11){
        if($scope.competitorPerformance.fromYear=="" &&   $scope.competitorPerformance.fromYear != null && $scope.competitorPerformance.fromYear !== undefined)  
            logger.logError("Please select From Year!");
        else if($scope.competitorPerformance.fromMonth=="" &&   $scope.competitorPerformance.fromMonth != null && $scope.competitorPerformance.fromMonth !== undefined)  
            logger.logError("Please select From Month!");
        else if ($scope.competitorPerformance.pol ==  "") 
            logger.logError("Please select Pol!");
        else if ($scope.competitorPerformance.pod ==  "") 
            logger.logError("Please select Pod!");
        else{
        for(var i=0;i<fName.length;i++){
            if(fName[i] == "xls" || fName[i] == "xlsx" || fName[i] == "XLS" || fName[i] == "XLSX"){
                var frmData=new FormData();
                frmData.append("file",excelfile);  
                frmData.append("fromMonth",$scope.competitorPerformance.fromMonth);
                frmData.append("fromYear",$scope.competitorPerformance.fromYear);
                frmData.append("pol",$scope.competitorPerformance.pol);
                frmData.append("pod",$scope.competitorPerformance.pod);
                $('.LoadingIndicator').show();
                if($scope.fileparam == 0){
                    var url = "app/competitorPerformanceCtrl/uploadfile" ;
                }
                else if($scope.fileparam == 1){
                    var url = "app/competitorPerformanceCtrl/uploadFileFormat1" ;
                }
                else if($scope.fileparam == 2){
                    var url = "app/competitorPerformanceCtrl/uploadFileFormat2" ;
                }
                else if($scope.fileparam == 3){
                    var url = "app/competitorPerformanceCtrl/uploadFileFormat3" ;
                }
                else if($scope.fileparam == 4){
                    var url = "app/competitorPerformanceCtrl/uploadFileFormat4" ;
                }
                 else if($scope.fileparam == 6){
                    var url = "app/competitorPerformanceCtrl/uploadFileFormat6" ;
                } 
                else if($scope.fileparam == 8){
                    var url = "app/competitorPerformanceCtrl/milahaService" ;
                }
                else if($scope.fileparam == 9){
                    var url = "app/competitorPerformanceCtrl/kat" ;
                }
                else if($scope.fileparam == 10){
                    var url = "app/competitorPerformanceCtrl/kpct" ;
                }
            }
        }
        }
        } else if(  $scope.fileparam == 5){
            if($scope.competitorPerformance.fromYear=="" &&   $scope.competitorPerformance.fromYear != null && $scope.competitorPerformance.fromYear !== undefined)  
                logger.logError("Please select From Year!");
            else if ($scope.competitorPerformance.pol ==  "") 
                logger.logError("Please select Pol!");
            else if ($scope.competitorPerformance.pod ==  "") 
                logger.logError("Please select Pod!");
            else{
                for(var i=0;i<fName.length;i++){
                    if(fName[i] == "xls" || fName[i] == "xlsx" || fName[i] == "XLS" || fName[i] == "XLSX"){
                        var frmData=new FormData();
                        frmData.append("file",excelfile);  
                        frmData.append("pol",$scope.competitorPerformance.pol);
                        frmData.append("pod",$scope.competitorPerformance.pod);
                        frmData.append("fromYear",$scope.competitorPerformance.fromYear);
                        $('.LoadingIndicator').show();
                      if($scope.fileparam == 5){
                           var url = "app/competitorPerformanceCtrl/uploadFileFormat5" ;
                       }
                }   
              }
            }
           
        }else if(  $scope.fileparam == 7){
                if($scope.competitorPerformance.fromYear=="" &&   $scope.competitorPerformance.fromYear != null && $scope.competitorPerformance.fromYear !== undefined)  
                    logger.logError("Please select From Year!");
                else if($scope.competitorPerformance.fromMonth=="" &&   $scope.competitorPerformance.fromMonth != null && $scope.competitorPerformance.fromMonth !== undefined)  
                    logger.logError("Please select From Month!");
                else{
                    for(var i=0;i<fName.length;i++){
                        if(fName[i] == "xls" || fName[i] == "xlsx" || fName[i] == "XLS" || fName[i] == "XLSX"){
                            var frmData=new FormData();
                            frmData.append("file",excelfile);  
                            frmData.append("fromMonth",$scope.competitorPerformance.fromMonth);
                            frmData.append("fromYear",$scope.competitorPerformance.fromYear);
                            $('.LoadingIndicator').show();
                           if($scope.fileparam == 7){
                                var url = "app/competitorPerformanceCtrl/galexServiceUpload" ;
                            }
                    }   
                  }
                }
            } else if($scope.fileparam == 11){
	            $('.LoadingIndicator').show();
                var url = "app/competitorPerformanceCtrl/cmnRptUpload" ;
                var frmData=new FormData();
                frmData.append("file",excelfile);  
                frmData.append("fromMonth",$scope.competitorPerformance.fromMonth);
                frmData.append("fromYear",$scope.competitorPerformance.fromYear);
                frmData.append("pol",$scope.competitorPerformance.pol);
                frmData.append("pod",$scope.competitorPerformance.pod);
            }
                $.ajax({
                    type : "POST",
                    url : url,
                    data : frmData,
                    contentType: false,
                    processData: false,
                    success : function(result) {
                        if(result.success){        
//                            $state.reload();
                            logger.logSuccess(result.message);
                            $scope.uploadFailAlertModalMsgCpr=result.message;
                            ngDialog.open({
                                template : 'uploadAlertModalCpr',
                                scope : $scope,
                                showClose: false
                            });
                            $('.LoadingIndicator').hide();
                        }else{
//                            logger.logError(result.message); 
                            toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                            $scope.uploadFailAlertModalMsgCpr =result.message; 
                            ngDialog.open({
                                template : 'uploadFailAlertModalCpr',
                                scope : $scope,
                                showClose: false
                            });
                            $('.LoadingIndicator').hide();
                        }
                        
                        }
                });
    }
    
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
     };
     
     
     
     $scope.exportData = function() {
         console.log($scope.competitorPerformance);
         
         
         if($scope.competitorPerformance.fromYear=="" &&   $scope.competitorPerformance.fromYear != null && $scope.competitorPerformance.fromYear !== undefined)   
             logger.logError("Please select From Year!");
         else if($scope.competitorPerformance.fromMonth=="" &&   $scope.competitorPerformance.fromMonth != null && $scope.competitorPerformance.fromMonth !== undefined)  
             logger.logError("Please select From Month!");
        
        else{
    $('.LoadingIndicator').show();
    $http.post('app/competitorPerformanceCtrl/generateCompetitorReport', $scope.competitorPerformance).success(function(data) {
        console.log(data);
        if (data.success == true) {
	        $('.LoadingIndicator').hide();
            logger.logSuccess("Report Exported successfully!");
            $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/CompetitorReport.xlsx" download="CompetitorReport.xlsx"></a>');
            $("#tbExcelExport").bind('click', function() {
             });
             $('#tbExcelExport').simulateClick('click');
        }
   }).error(function(data) {
	    $('.LoadingIndicator').hide();
        logger.logError("Error Please Try Again");
    });
 }
};  


$scope.flsExportData = function() {
     
    if($scope.competitorPerformance.fromYear=="" &&   $scope.competitorPerformance.fromYear != null && $scope.competitorPerformance.fromYear !== undefined)   
        logger.logError("Please select From Year!");
    else if($scope.competitorPerformance.fromMonth=="" &&   $scope.competitorPerformance.fromMonth != null && $scope.competitorPerformance.fromMonth !== undefined)  
        logger.logError("Please select From Month!");
 
   else{
	$('.LoadingIndicator').show();
$http.post('app/competitorPerformanceCtrl/generateCompReportFLS', $scope.competitorPerformance).success(function(data) {
   console.log(data);
   if (data.success == true) {
	$('.LoadingIndicator').hide();
       logger.logSuccess("Report Exported successfully!");
       $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/CompetitorReport.xlsx" download="CompetitorReport.xlsx"></a>');
       $("#tbExcelExport").bind('click', function() {
        });
        $('#tbExcelExport').simulateClick('click');
   }
}).error(function(data) {
	$('.LoadingIndicator').hide();
   logger.logError("Error Please Try Again");
});
   }
 
};  


$scope.newExportData = function() {
    
    if($scope.competitorPerformance.fromYear=="" &&   $scope.competitorPerformance.fromYear != null && $scope.competitorPerformance.fromYear !== undefined)   
        logger.logError("Please select From Year!");
    else if($scope.competitorPerformance.fromMonth=="" &&   $scope.competitorPerformance.fromMonth != null && $scope.competitorPerformance.fromMonth !== undefined)  
        logger.logError("Please select From Month!");
 
   else{
	$('.LoadingIndicator').show();
$http.post('app/competitorPerformanceCtrl/generateCompReport', $scope.competitorPerformance).success(function(data) {
   console.log(data);
   if (data.success == true) {
	   $('.LoadingIndicator').hide();
       logger.logSuccess("Report Exported successfully!");
       $('#exportXl1').append('<a id="tbExcelExport1" stype="display:none" href="filePath/Competitor_Report.xlsx" download="Competitor_Report.xlsx"></a>');
       $("#tbExcelExport1").bind('click', function() {
        });
        $('#tbExcelExport1').simulateClick('click');
   }
}).error(function(data) {
	$('.LoadingIndicator').hide();
   logger.logError("Error Please Try Again");
});
   }
 
};  

$scope.closeErrorDialog = function() {
    ngDialog.close();
}            
  
});




app.controller('CompetitorPerformanceViewCtrl', function($scope,$state , $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams,toaster) {
   
    $scope.competitorPerformance = {
            mmrId:'',
            title:'',
            mloName:'',
            mmrMonth:'',
            mmrYear:'',
            nonJv:'',
            pod:'',
            pol:'',
            ssfShare:'',
            title:0,
            totalCumulative:'',
            totalJv:'',
                          
        dtlList:[]
    }; 
    
    
    var mmrId = $stateParams.id;
    
    $scope.rowCollection = [];
    $http.post('app/competitorPerformanceCtrl/getDetails', mmrId).success(function(data) {
        console.log(data);
        $scope.competitorPerformance = data.objCompetitorPerformanceBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.cancel = function() {
        $state.go("app.operations.opsreports.CompetitorPerformance");

    };
    
  
});
