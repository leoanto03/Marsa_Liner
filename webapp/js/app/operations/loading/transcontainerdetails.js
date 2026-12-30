app.controller('transContainerTraceCtrl', function($scope, $rootScope,sharedProperties,validationService,toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    
    $scope.translo={vessel:'',
            voyage:'',
            port:'',
            fromdate:'',
            todate:''
    }
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.portList=[];
    $scope.dropdown=function(){
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
     /*   $http.post('app/transcontdetail/vessel').success(function(data) {
                $scope.vesselList=data.lCommonUtilityBean;                
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/
        $('#fromdateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        })
         $("#fromdateDate").on("dp.change", function(e) {
             $scope.translo.fromdate= $("#fromdate").val();
         });

        $('#todateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        })
        $("#todateDate").on("dp.change", function(e) {
            $scope.translo.todate= $("#todate").val();
        });
        
    }
    $scope.$watch('translo.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyageport',newValue).success(function(data) {
                $scope.portList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.portList=[];
            $scope.translo.port='';
        }
     });
    
    $scope.$watch('translo.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList=data; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.portList=[];
            $scope.translo.port='';
            $scope.voyageList=[];
            $scope.translo.voyage='';
        }
     });
    
    $scope.rowCollection=[];
    $scope.submit=function(){
        console.log($scope.translo);
        $http.post('app/transcontdetail/transtrace',$scope.translo).success(function(data) {
            $scope.rowCollection=data.lTransContainerDetailsBean; 
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
    }
    
    $scope.excel=function(rowCollection){  
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();        
               
        $scope.filename="TransContainerDetails"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
       var filename="TransContainerDetails"+day+""+mon+""+yr+""+n+""+s+""+ms+"";
        var objWholeData = {

               'lTransContainerDetailsBean'  : rowCollection,
                'filename': filename

          };  
        if(rowCollection==undefined || rowCollection.length==0 || rowCollection==null){
            $http.post('app/transcontdetail/transtrace',$scope.translo).success(function(data) {
                $scope.rowCollection=data.lTransContainerDetailsBean; 
                var objWholeData = {
                        'lTransContainerDetailsBean'  : rowCollection,
                        'filename': filename
                   };  
                $http.post("app/transcontdetail/generateExcel",objWholeData).success(function(response) {
                    
                    $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>');
                    
                     $("#tbExcelExport").bind('click', function() {
                    });
                    $('#tbExcelExport').simulateClick('click');

             }).error(function(result) {
                 logger.logError("Error Please Try Again");
             });
                
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
          
        }else{
            $http.post("app/transcontdetail/generateExcel",objWholeData).success(function(response) {
                

                
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/TransContainerDetails.xlsx" download="TransContainerDetails.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {
                });
                $('#tbExcelExport').simulateClick('click');

         }).error(function(result) {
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

        
    }
    
    
    $scope.submit();
    $scope.dropdown();

});
app.controller('transContainerDetCtrl', function($scope, $rootScope,sharedProperties,validationService,toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
    
    $scope.translo={vessel:'',
            voyage:'',
            port:'',
            fromdate:'',
            todate:''
    }
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.portList=[];
    $scope.dropdown=function(){
        
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    /*    $http.post('app/transcontdetail/vessel').success(function(data) {
                $scope.vesselList=data.lCommonUtilityBean;                
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/
        $('#fromdateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        })
         $("#fromdateDate").on("dp.change", function(e) {
             $scope.translo.fromdate= $("#fromdate").val();
         });

        $('#todateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        })
        $("#todateDate").on("dp.change", function(e) {
            $scope.translo.todate= $("#todate").val();
        });
        
    }
    $scope.$watch('translo.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyageport',newValue).success(function(data) {
                $scope.portList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.portList=[];
            $scope.translo.port='';
        }
     });
    
    $scope.$watch('translo.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList=data; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
            $scope.portList=[];
            $scope.translo.port='';
            $scope.voyageList=[];
            $scope.translo.voyage='';
        }
     });
    
    $scope.rowCollection=[];
    $scope.submit=function(){
        console.log($scope.translo);
        $http.post('app/transcontdetail/submit',$scope.translo).success(function(data) {
            $scope.rowCollection=data.lTransContainerDetailsBean; 
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
    }
    
    $scope.excel=function(rowCollection){  
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();        
               
        $scope.filename="TransContainerDetails"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
       var filename="TransContainerDetails"+day+""+mon+""+yr+""+n+""+s+""+ms+"";
        var objWholeData = {

               'lTransContainerDetailsBean'  : rowCollection,
               'filename': filename
          };  
 console.log("whole data");
 
     $http.post('app/transcontdetail/submit',$scope.translo).success(function(data) {
        
         var objWholeData = {

                 'lTransContainerDetailsBean'  : data.lTransContainerDetailsBean,
                 'filename': filename
            };  
     $http.post("app/transcontdetail/generateExcel",objWholeData).success(function(response) {
         

         
         $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/TransContainerDetails.xlsx" download="TransContainerDetails.xlsx"></a>');
         $("#tbExcelExport").bind('click', function() {
         });
         $('#tbExcelExport').simulateClick('click');

  }).error(function(result) {
      logger.logError("Error Please Try Again");
  });
     }).error(function(data) {
         logger.logError("Error Please Try Again");
     });
         
  
      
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

        
    }
    
    
    $scope.submit();
    $scope.dropdown();
});