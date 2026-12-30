 
app.controller('platsPriceCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,
        $modal, utilsService, sharedProperties, $state, $stateParams, validationService, toaster) {
 
    $scope.finYearList = [ {"id" : "2017","text" : "2017"},{"id" : "2016","text" : "2016"},{"id" : "2015","text" : "2015"},{"id" : "2014","text" : "2014"},
                     {"id" : "2013","text" : "2013"},{"id" : "2012","text" : "2012"},{"id" : "2011","text" : "2011"},
                     {"id" : "2010","text" : "2010"}];
    $scope.portList = [];
        
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150; 
    
    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });

    
    $scope.platsData = {
            plattsPriceRefId:'',finYear:'',platsDate:'',port:'',meanIfo:'', meanIf:'', meanMgo:'',fromDate : '' , toDate : '',
            meanMdo:'', lowIfo:'', lowIf:'', lowMgo:'',lowMdo:'',highIfo:'', highIf:'', highMgo:'',highMdo:''
          
    };
  
    $scope.isUpdate = false;
    
    $scope.plattsPriceRefId=true;
    $scope.finYear=true;
    $scope.platsDate=true;
    $scope.lowIfo=true;
    $scope.highIfo=true;
    $scope.meanIfo=true;
    $scope.lowMgo=true;
    $scope.highMgo=true;
    $scope.meanMgo=true;
    
/*    $scope.platsDataList = [ {"id" : "finYear","title" : "finYear","directive" : "column","isDefault" : "false","isDraggable" : "true","visisble" : "true"},
                             {"id" : "platsDate","title" : "platsDate","directive" : "column","isDefault" : "false","isDraggable" : "true","visisble" : "true"}];
    */
    
    $scope.getList = function(finYear) {
        var url = 'app/plattsPrice/list?finYear='+ finYear;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                if(data.lPlattsPrice.length !=0){
                $scope.rowCollection = $scope.rowCollection.concat(data.lPlattsPrice);
                $scope.platsData = angular.copy($scope.platsData);
            }else{
                $scope.rowCollection = [];
            }
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

     
    $scope.selectallGroup = true;
    $scope.selectAll = function(value){
        for(var index in $scope.platsData){
            console.log($scope.platsData[index])
            var colum = $scope.platsData[index];
            if(colum.isDefault == false){
                if(value == true){
                    colum.visible = true;
                }else{
                    colum.visible = false;
                }
            }
        }
            
    }
    
    $scope.selectedVisibility = [];
    $scope.getSelectedColumn=function(index){
        
        var value = $scope.platsData.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if(indexExsists ==-1)
            {
                $scope.selectedVisibility.push(value);
            }
        console.log($scope.platsData )
    };
    
    $scope.onDropComplete = function (index, obj, evt) {
        var otherIndex = $scope.platsData.indexOf(obj);
        
        if(index !=undefined){
            $scope.platsData.splice(otherIndex, 1);
            $scope.platsData.splice(index, 0, obj);
        }

        else if(index = "undefined"){
            $scope.platsData.splice(otherIndex, 1);
            $scope.platsData.splice($scope.platsDataList.length, 0, obj);
        }
    };
    
    
    
    
     
    $scope.getPlatsPortList = function(){
        $http.get('app/plattsPrice/getPlatsPortList').success(function(data) {
            if (data.success) {
                $scope.portList = data.lPlattsPriceBean;
            }
        }).error(function(data) {
        });
    }
     $scope.getPlatsPortList();
    
     
    /**
     * fetch Selected Claim Vessel
     */
    $scope.fetchSelectedportList=function($model,platsData){
        if($scope.portList.length>0){
            angular.forEach($scope.portList, function(key,index){
                if ($model === key.id){
                    platsData.port = key.id;    
                }else{
                    platsData.port=$model;
                }  
            })
              
           
        }else{
            if(platsData.port==undefined && platsData.port==null)
                platsData.port=$model;
            
            else
                platsData.port="";
           // $scope.getList($scope.platsData.finYear); 
        }
        return platsData.port;
      } 
    
    
    /**
     * add Claim Vessel
     */
    $scope.addPlatsPort = function(newPortValue){
        if(newPortValue!="" && newPortValue!=undefined && newPortValue!=null){
            $http.post('app/plattsPrice/addPort?newPortValue='+newPortValue).success(function(response) {
                if(response.success == true){
                    logger.logSuccess("Port Updated Successfully");
                    $scope.getPlatsPortList();
                    $scope.platsData.port=newPortValue;
                }else{
                    logger.logError("Port Already Exists");
                }
            })
        }else{
            logger.logError("Please Enter Port..!");
        }
       
    }
    
 
    
    /** 
     Save and Update Functionality **************************
     */
    $scope.save = function(platsPriceForm, platsData) {
        
         if (new validationService().checkFormValidity($scope.platsPriceForm)) {
            $http.post('app/plattsPrice/insert', $scope.platsData).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Saved successfully");
                    $scope.rowCollection = [];
                    $scope.getList($scope.platsData.finYear);
                        $scope.cancel();
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.platsPriceForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };

    $scope.update = function(platsPriceForm, platsData) {
        console.log("$scope.platsData:::::::::::::;;UPDATE:::::::::::::::::");
        console.log($scope.platsData);
        if (new validationService().checkFormValidity($scope.platsPriceForm)) {
            $http.post('app/plattsPrice/update', $scope.platsData).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Updated successfully");
                    $scope.rowCollection = [];
                    $scope.getList($scope.platsData.finYear);
                    
                    $scope.cancel();
                } else {
                    logger.logError("Error.Unable to Update");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to Update");
            })
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.platsPriceForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };
    
    
    $scope.reset= function(){
        if($scope.isUpdate = false){
            $scope.platsData = {
                    plattsPriceRefId:'',finYear:'',platsDate:'',port:'',meanIfo:'', meanIf:'', meanMgo:'',
                    meanMdo:'', lowIfo:'', lowIf:'', lowMgo:'',lowMdo:'',highIfo:'', highIf:'', highMgo:'',highMdo:''
                  
            };
            $scope.platsPriceForm.$setPristine();    
        }       
    }
    $scope.cancel= function(){
        $scope.platsData = {
                plattsPriceRefId:'',finYear:'',platsDate:'',port:'',meanIfo:'', meanIf:'', meanMgo:'',
                meanMdo:'', lowIfo:'', lowIf:'', lowMgo:'',lowMdo:'',highIfo:'', highIf:'', highMgo:'',highMdo:''
              
        };
        angular.copy($scope.platsData);
        $scope.platsPriceForm.$setPristine();
        $scope.isUpdate = false;
    }

    $scope.$watch('platsData.finYear', function(newValue, oldValue) {
        //$state.go($state.current, {}, {reload: true});
        if(newValue != ''){
            $scope.getList($scope.platsData.finYear);
        }
    });
    
  
    
    $scope.getGridList = function() {
        $scope.finYear = new Date().getFullYear();
        var url = 'app/plattsPrice/list?finYear='+ $scope.finYear;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lPlattsPrice);
                console.log("$scope.rowCollection:::::::::::::::");
                console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getGridList();
    
    

    $scope.editRow = function(plattsPriceRefId) {
        debugger;
        if (!utilsService.isUndefinedOrNull(plattsPriceRefId)) {
            $scope.platsData = {
                    plattsPriceRefId : 0
                };
            $scope.isUpdate = true;
            $scope.getEditData(plattsPriceRefId);
        }
       
    }
    
    
    $scope.getEditData = function(plattsPriceRefId) {
        debugger;
        $http.get('app/plattsPrice/getEditData?plattsPriceRefId='+plattsPriceRefId).success(function(data) {
            if (data.success) {
                  $scope.platsData = data.plattsPriceBean;
            }
        }).error(function(data) {
        });
    };

     $scope.deleteRow = function(plattsPriceRefId, index) {
        debugger;
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/plattsPrice/delete/' + plattsPriceRefId;
            $http.get(myURL).success(function(data) {
                if (data.success) {
                    $scope.displayedCollection.splice(findObjectIndex(plattsPriceRefId, $scope.displayedCollection, 'plattsPriceRefId'), 1);
                    logger.logSuccess("Record deleted successfully");
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logError("Error Occurred");
            });
        });
    };
  
    
    /***
     * form
     */
    
    if (!utilsService.isUndefinedOrNull($stateParams.plattsPriceRefId)) {
        debugger;
        $scope.platsData.plattsPriceRefId = $stateParams.plattsPriceRefId;
        $scope.isUpdate = true;
       
    }
    
    
    $scope.calculateMean380=function(){
        debugger;
        $scope.platsData.lowIfo = isNaN($scope.platsData.lowIfo) || "" == $scope.platsData.lowIfo ? 0: $scope.platsData.lowIfo;
        $scope.platsData.highIfo = isNaN($scope.platsData.highIfo) || "" == $scope.platsData.highIfo ? 0:$scope.platsData.highIfo;
                    var amt = (parseFloat($scope.platsData.lowIfo)+parseFloat($scope.platsData.highIfo))/2;
                    $scope.platsData.meanIfo = amt.toFixed(2);
     }
    
    $scope.calculateMean180=function(){
        debugger;
        $scope.platsData.lowIf = isNaN($scope.platsData.lowIf) || "" == $scope.platsData.lowIf ? 0: $scope.platsData.lowIf;
        $scope.platsData.highIf = isNaN($scope.platsData.highIf) || "" == $scope.platsData.highIf ? 0:$scope.platsData.highIf;
                    var amt = (parseFloat($scope.platsData.lowIf)+parseFloat($scope.platsData.highIf))/2;
                    $scope.platsData.meanIf = amt.toFixed(2);
     }
    
    $scope.calculateMeanMgo=function(){
        debugger;
        $scope.platsData.lowMgo = isNaN( $scope.platsData.lowMgo) || "" ==  $scope.platsData.lowMgo ? 0:  $scope.platsData.lowMgo;
        $scope.platsData.highMgo = isNaN($scope.platsData.highMgo) || "" == $scope.platsData.highMgo ? 0:$scope.platsData.highMgo;
                    var amt = (parseFloat($scope.platsData.lowMgo)+parseFloat($scope.platsData.highMgo))/2;
                    $scope.platsData.meanMgo = amt.toFixed(2);
     }
    
    $scope.calculateMeanMdo=function(){
        debugger;
        $scope.platsData.lowMdo = isNaN($scope.platsData.lowMdo) || "" == $scope.platsData.lowMdo ? 0: $scope.platsData.lowMdo;
        $scope.platsData.highMdo = isNaN($scope.platsData.highMdo) || "" == $scope.platsData.highMdo ? 0:$scope.platsData.highMdo;
                    var amt = (parseFloat($scope.platsData.lowMdo)+parseFloat($scope.platsData.highMdo))/2;
                    $scope.platsData.meanMdo = amt.toFixed(2);
     }
    
    
    
    $scope.sendmail= function(obj){
        $scope.platsData.fromDate = $('#fromDate').val();
        $scope.platsData.toDate = $('#toDate').val();
        console.log("date")
        console.log( $scope.platsData.fromDate)
         console.log( $scope.platsData.toDate)
        if(($scope.platsData.fromDate != undefined && $scope.platsData.fromDate != '')
                &&($scope.platsData.toDate != undefined && $scope.platsData.toDate != '')){
                       $http.post('app/plattsPrice/sendMail',obj).success(function(response) {
               if(response.success ==  true){
                   logger.logSuccess(' Mail sent Successfully..!');
               }else{
                   logger.logError('No Records Found . Mail Not SEnt');
               }
            });
       }else{
           if($scope.platsData.toDate =='' && $scope.platsData.fromDate == '')
               {
               logger.logError("Please select fromDate and toDate range");
        }
        if($scope.platsData.toDate !='' && $scope.platsData.fromDate == '')
        
        {
            logger.logError("Please select fromDate"); 
        }
        if ($scope.platsData.toDate =='' && $scope.platsData.fromDate != '')
            {
            debugger;
            logger.logError("Please select toDate"); 
            }
    }
    
    } 
    
    
    $scope.search= function(obj){
        $scope.platsData.fromDate = $('#fromDate').val();
        $scope.platsData.toDate = $('#toDate').val();
        console.log("date")
        console.log( $scope.platsData.fromDate)
         console.log( $scope.platsData.toDate)
        if(($scope.platsData.fromDate != undefined && $scope.platsData.fromDate != '')
                &&($scope.platsData.toDate != undefined && $scope.platsData.toDate != '')){
                       $http.post('app/plattsPrice/search',obj).success(function(response) {
               if(response.success ==  true){
                   $scope.rowCollection = response.lPlattsPrice;
               }else{
                   logger.logError('No Records Found . ');
               }
            });
       }else{
           if($scope.platsData.toDate =='' && $scope.platsData.fromDate == '')
               {
               logger.logError("Please select fromDate and toDate range");
        }
        if($scope.platsData.toDate !='' && $scope.platsData.fromDate == '')
        
        {
            logger.logError("Please select fromDate"); 
        }
        if ($scope.platsData.toDate =='' && $scope.platsData.fromDate != '')
            {
            debugger;
            logger.logError("Please select toDate"); 
            }
    }
    
    } 
    
    
    
 $scope.Export = function(obj) {
     $scope.platsData.fromDate = $('#fromDate').val();
     $scope.platsData.toDate = $('#toDate').val();
        $scope.platsData.filePath="filePath/PlattsPrice.xlsx";
        $scope.platsData.fileName="PlattsPrice.xlsx";
         $http.post('app/plattsPrice/exportExcel',obj).success(function(data) {
            console.log(data);
            console.log(data.fileName);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $("#XLExport").bind('click', function() {
                });
                $('#XLExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
 }
  

    
    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileUpload',
            scope : $scope
        });
    };
    
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

       
    
    $rootScope.fileupload = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/plattsPrice/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if(result.success){
                            logger.logSuccess(result.message);
                        }else{
                            logger.logError(result.message);    
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    
    $scope.downloadFile=function(){
        $("#tbPPdfExport").bind('click', function() {
        });
        $('#tbPPdfExport').simulateClick('click');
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
