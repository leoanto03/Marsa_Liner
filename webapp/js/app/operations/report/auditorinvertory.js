app.controller('auditorinvertoryCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter) {
    $scope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $scope.hideBreadcrumb=true;
    $scope.hideUploadIcon=true;
    $scope.hideDownloadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.hideDownloadIcon=false;
    $scope.fileNewUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileNewModal',
            scope : $scope
        });
    };
    
    $scope.translo ={dischargeVessel:'',
            dischargerotation:'',
            customer:'',
            connvoyage:'',
            connrotation:''
            }
    
    $scope.resetData=function(){
        $scope.translo ={dischargeVessel:'',
                dischargerotation:'',
                customer:'',
                connvoyage:'',
                connrotation:''
                }
        $scope.rowCollection=[];
    }
    
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.customerList = datas.lQuotationBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $http.post('app/auditinventupload/reportDesign').success(function(data) {

        $scope.messageHeaderList = data.headerList;
        $scope.columnHeader = data.headerList;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $scope.getData=function(auditrept){
        $http.post('app/auditinventupload/search', $scope.translo).success(function(data) {
            $scope.rowCollection   =data.lAuditInventoryUploadBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.bulkDelete = function() {
        $scope.obj = {
                lAuditInventoryUploadBean : $scope.rowCollection
        };
        var selectedList = $filter('filter')($scope.rowCollection, {
            select : true
        });
        if (selectedList == '' || selectedList == undefined || selectedList.length == 0 ) {         
           logger.logError("No data selected for delete");
        }else{            
        $http.post('app/auditinventupload/bulkDelete', $scope.obj).success(function(data) {
            if (data.success == true) {
                logger.logSuccess(data.message);          
                $scope.getData();
            } else {
                logger.logError(data.message);
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      
        }
    }
    $scope.exportExcelfile = function() {
              
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
       
        $scope.filename="YAI"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="YAI"+day+""+mon+""+yr+""+n+""+s+""+ms;

        $scope.translo.type='search';
        
        $http.post('app/auditinventupload/excelexport', $scope.translo).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.downloadNewFile = function() {
        $("#tbnewExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbnewExport').simulateClick('click');
    }
    $scope.matchingExcelfile = function() {
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
       
        $scope.filename="MATCHINGLIST"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="MATCHINGLIST"+day+""+mon+""+yr+""+n+""+s+""+ms;

        $scope.translo.type='matching';
        
        $http.post('app/auditinventupload/excelexport', $scope.translo).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
 $scope.pendingExcelfile = function() {
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
       
        $scope.filename="DISCREPANCYLIST"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="DISCREPANCYLIST"+day+""+mon+""+yr+""+n+""+s+""+ms;

        $scope.translo.type='pending';
        
        $http.post('app/auditinventupload/excelexport', $scope.translo).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.uploadFileUpload = function() {
        ngDialog.close();
        if($scope.excelfile!=undefined && $scope.excelfile!='' ){
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
      
        var fName = [];
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();       
        
        $scope.filename="RESULT_EXCEL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i].toLowerCase() == "xlsx" || fName[i].toLowerCase() == "xls") {
               $scope.filepath="tempfiles/"+fileExtension;
               $scope.filedownload=fileExtension;
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("filename", $scope.filename);
                $.ajax({
                    type : "POST",
                    url : "app/auditinventupload/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                      
                        if (result.success==true) {
                            logger.logSuccess("File uploaded successfully");
                            
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }
        else{
            logger.logError("Please select file");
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

});
app.controller('auditorinvertoryContCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter) {

    $scope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $scope.hideBreadcrumb=true;
    $scope.hideUploadIcon=true;
    $scope.hideDownloadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.hideDownloadIcon=false;
    $scope.fileNewUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileNewModal',
            scope : $scope
        });
    };
    
    $scope.translo ={
            load_Voyage_No:'',
            load_Rotation:'',
            voyage_No:'',
            discharge_Rotation:''
            }
    
    $scope.resetData=function(){
        $scope.translo ={  
                load_Voyage_No:'',
                load_Rotation:'',
                voyage_No:'',
                discharge_Rotation:''
                }
        $scope.rowCollection=[];
    }
    
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };
   
    $http.post('app/auditinventupload/reportContDesign').success(function(data) {

        $scope.messageHeaderList = data.headerList;
        $scope.columnHeader = data.headerList;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $scope.getData=function(auditrept){
        $http.post('app/auditinventupload/searchcont', $scope.translo).success(function(data) {
            $scope.rowCollection   =data.lAuditInventoryContBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.bulkDelete = function() {
        $scope.obj = {
                lAuditInventoryUploadBean : $scope.rowCollection
        };
        var selectedList = $filter('filter')($scope.rowCollection, {
            select : true
        });
        if (selectedList == '' || selectedList == undefined || selectedList.length == 0 ) {         
           logger.logError("No data selected for delete");
        }else{            
        $http.post('app/auditinventupload/bulkDelete', $scope.obj).success(function(data) {
            if (data.success == true) {
                logger.logSuccess(data.message);          
                $scope.getData();
            } else {
                logger.logError(data.message);
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      
        }
    }
    $scope.exportExcelfile = function() {
              
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
       
        $scope.filename="YAI"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="YAI"+day+""+mon+""+yr+""+n+""+s+""+ms;

        $scope.translo.type='search';
        
        $http.post('app/auditinventupload/contexcelexport', $scope.translo).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.downloadNewFile = function() {
        $("#tbnewExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbnewExport').simulateClick('click');
    }
    $scope.matchingExcelfile = function() {
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
       
        $scope.filename="MATCHINGLIST"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="MATCHINGLIST"+day+""+mon+""+yr+""+n+""+s+""+ms;

        $scope.translo.type='matching';
        
        $http.post('app/auditinventupload/contexcelexport', $scope.translo).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
 $scope.pendingExcelfile = function() {
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
       
        $scope.filename="DISCREPANCYLIST"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="DISCREPANCYLIST"+day+""+mon+""+yr+""+n+""+s+""+ms;

        $scope.translo.type='pending';
        
        $http.post('app/auditinventupload/contexcelexport', $scope.translo).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.uploadFileUpload = function() {
        ngDialog.close();
        if($scope.excelfile!=undefined && $scope.excelfile!='' ){
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
      
        var fName = [];
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();       
        
        $scope.filename="DISCREPANCYLIST"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        fName = fileExtension.split(".");
       // for (var i = 0; i < fName.length; i++) {
           // if (fName[i].toLowerCase() == "xlsx" || fName[i].toLowerCase() == "xls") {
               $scope.filepath="tempfiles/"+fileExtension;
               $scope.filedownload=fileExtension;
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("filename", $scope.filename);
                $.ajax({
                    type : "POST",
                    url : "app/auditinventupload/uploadFileCont",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                      
                        if (result.success==true) {
                            logger.logSuccess(result.message);
                            $('#exportXl').remove();
                            $('.test').append('<div id="exportXl"></div>');
                          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                          $('#exportXl').append(file);
                            $("#tbExcelExport").bind('click', function() {
                                //  alert('clicked');

                            });
                            $('#tbExcelExport').simulateClick('click');
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
         //   }

     //   }
    }
        else{
            logger.logError("Please select file");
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


});
   