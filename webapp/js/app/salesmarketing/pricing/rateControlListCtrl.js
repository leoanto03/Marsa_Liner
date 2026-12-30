'use strict';

app.controller('rateControlBulkModifyCtrl', function($filter,$scope, $rootScope, $http,ngDialog,$location, logger, utilsService,$state,sharedProperties,$window,$timeout) {
    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    
    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
    };

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
   
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    $scope.portList=[];
    $http.get('app/Quotation/getPort').success(function(datas) {
        $scope.port = datas.lQuotationBean;
        angular.forEach(datas.lQuotationBean, function(value, key) {
            $scope.portList.push(value.id);
        });

        $timeout(function() {
            $('#pol').multiselect('deselectAll', false);
            $('#pol').multiselect('updateButtonText');
            $("#pol").multiselect('rebuild');

        }, 2, false);

        $timeout(function() {
            $('#pod').multiselect('deselectAll', false);
            $('#pod').multiselect('updateButtonText');
            $("#pod").multiselect('rebuild');

        }, 2, false);

    }).error(function(data) {

    });
    
    $('#validtilldate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false    
    }) ;
    
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    });
    $scope.ratecontrol={
            todate:'',
            pol:'',
            pod:''
    }
$("#validtilldate").on("dp.change", function(e) {       
        
        var to =e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
        if(e.date._i.d+1<10 && e.date._i.M+1<10){
            to ="0"+e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
        }else if(e.date._i.M+1<10){
            to =e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
        }else if(e.date._i.d+1<10){
            to ="0"+e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
        }
        $scope.validtill=to;
          angular.forEach($scope.rowCollection, function(bean, idx) {      
              $('#subValidTo' + idx).val(to)
            bean.endDate = $scope.validtill;        
           
        });
       

    });
    $scope.selectAll=function(selectall){
        
        angular.forEach($scope.rowCollection, function(row, index) {
         
                row.select=selectall;
           
            
            
        });
}
$scope.selectone=function(obj){
    var obj1 = $filter('filter')($scope.rowCollection, {
         select :  true
     },true);
 
     
    if(obj!=undefined && obj1.length==$scope.rowCollection.length ){
        $scope.selectall=true;
    }else{
        $scope.selectall=false;
    }
}
    $scope.extendquot=function(){
        angular.forEach($scope.rowCollection, function(bean, idx) { 
            bean.todate = $('#subValidTo' + idx).val();

        });
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });
        if(obj==undefined ||obj =='' || obj==null || obj.length==0){
            logger.logError("Please select atleast one data to extend");
        }else{      
        $scope.obj ={
                "lRateControlBean":obj
        }
        
        $http.post('app/ratecontrol/extendRate', $scope.obj).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess(datas.message);
                $scope.rowCollection = [];
            } else {
                logger.logError(datas.message);
            }
        }).error(function(data) {

        });        
        }
    }
    $scope.createnewQuote = function(value) {
        $scope.ratecontrol={
                todate:'',
                pol:'',
                pod:''
        }
        $scope.ratecontrol.todate = $('#validTo').val();
      
        if ($scope.pol != undefined && $scope.pol != '' && $scope.pol.length > 0) {
            $scope.ratecontrol.pol = $scope.pol.join("','");
        }

        if ($scope.pod != undefined && $scope.pod != '' && $scope.pod.length > 0) {
            $scope.ratecontrol.pod = $scope.pod.join("','");
        }
 

        $http.post('app/ratecontrol/selectExtend', $scope.ratecontrol).success(function(datas) {
            $scope.rowCollection = datas.lRateControlBean;
            $timeout(function() {
                angular.forEach($scope.rowCollection, function(bean, idx) {
                     
                        $('#subValidToDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,

                        });
                      
                    

                });

            }, 1000);

        }).error(function(data) {

        });
    }
});
app.controller('rateControlListCtrl', function($filter,$scope, $rootScope, $http,ngDialog,$location, logger, utilsService,$state,sharedProperties,$window) {
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=false;
    $scope.showExcel=true;
    $scope.showbulkmodification=true;
    
    $scope.containerTypeList=[];
    
    $scope.fileUpload = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'rateCntrlbulkfileupload',
                scope : $scope
            });
        }

    }

    $scope.excel=function(){
          
          var d = new Date();
          var n = d.getMinutes();
          var s = d.getSeconds();
          var mon=Number(d.getMonth())+1;
          var day=d.getDate();
          var yr=d.getFullYear();
          var ms=d.getMilliseconds();
          
          
          $scope.filename="RateControl"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
          
          var filename="RateControl"+day+""+mon+""+yr+""+n+""+s+""+ms;
          
          $http.post('app/ratecontrol/excelexport', filename).success(function(data) {
              

              $('#exportExcelXl').remove();
              $('.excel').append('<div id="exportExcelXl"></div>');
                      var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                  
                     $('#exportXl').append(file);
                     $("#tbExcelExport").bind('click', function() {
                     });
                     $('#tbExcelExport').simulateClick('click');

              
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
          
      }
    $scope.downloadbulkFile = function() {
        $("#tbbulkExport").bind('click', function() {
            // alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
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
    $rootScope.uploadbulkRateCtrlFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $rootScope.uploadBulkRateCtrlFileUpload = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i].toUpperCase() == "XLS" || fName[i].toUpperCase() == "XLSX") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/ratecontrol/bulkuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExport").bind('click', function() {

                        });
                        $('#tbResultExport').simulateClick('click');

                        if (result.success) {
                            logger.logSuccess(result.message);
                            $scope.getTranslationList();
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }
    $scope.downloadbulkFile = function() {
        $("#tbbulkExport").bind('click', function() {
            // alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
    }
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;
    
    $scope.selectAll=function(selectall){
            
            angular.forEach($scope.rowCollection, function(row, index) {
             
                    row.select=selectall;
               
                
                
            });
    }
    $scope.deleteSelected =function(){
        var obj1 = $filter('filter')($scope.rowCollection, {
            select :  true
        },true);
        if(obj1==undefined || obj1.length==0){
            logger.logError("Please select the atleast one row");
        }else{
          
            $scope.idata={
                    lRateControlBean:obj1
            }
            ngDialog.openConfirm().then(function() {
            $http.post('app/ratecontrol/bulkdelete',$scope.idata).success(function(data) {
                if (data) {
                    logger.logSuccess("Deleted successfully");
                    $scope.getRateControlList();
                } else {
                    logger.logError("Error Please Try Again");
                  
                }
              
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            });
        }
        
    }
    $scope.selectone=function(obj){
       var obj1 = $filter('filter')($scope.rowCollection, {
            select :  true
        },true);
    
        
       if(obj!=undefined && obj1.length==$scope.rowCollection.length ){
           $scope.selectall=true;
       }else{
           $scope.selectall=false;
       }
}
    $scope.emptyObject={};
    
    $scope.add = function() {
        $state.go('app.salesmarketing.pricing.ratecontrol.rateControlAdd'); 
        
        $http.get('app/ratecontrol/getContainerTypeList').success(function(data) {
            console.log(data);
             sharedProperties.setObject(data);
         }).error(function(data) {
             logger.logError("Error Please Try Again");
         });
    };  
    
    $scope.showEmptyLabel = false;    
    
    $scope.editRow = function(rateControlCode,IndexVal) {
        $location.path('/rateControlList/rateControladd/edit/' + rateControlCode);
    };
    
    $scope.bulkmodification = function(rateControlCode,IndexVal) {
        $location.path('/rateControlList/bulkmodify');
    };
 
    $scope.getRateControlListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/ratecontrol/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.pushRateControlListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    $scope.getRateControlList = function() {
        console.log('inside');
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        var start = new Date().getTime();
        var url = 'app/ratecontrol/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        console.log($scope.quotation);
    };
    
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lRateControlBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lRateControlBean);

        }
    };

    $scope.pushRateControlListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lRateControlBean)) {
            
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lRateControlBean);
            sharedProperties.setObject($scope.emptyObject);

        }
    };

 /*   $scope.getRateControlList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getRateControlListUtil($scope.limitCount, $scope.offsetCount);
    };*/

    $scope.getRateControlList();
    
    /**
     * Delete Row
     */
    $scope.deleteRow = function(rCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/ratecontrol/delete';
            $http({
                method : 'post',
                url : myURL,
                data : rCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Rate Control!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
});
