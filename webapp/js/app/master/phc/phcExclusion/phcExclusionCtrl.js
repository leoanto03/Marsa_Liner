/**
 * list page
 */

app.controller('phcExclusionListCtrl', function($scope, $controller, $window, sharedProperties, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService, $state, validationService) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.isEdit = false;
    $scope.emptyObject = {};
    $scope.showExcel=true;
    $scope.add = function() {
        $state.go('app.master.phc.phcExclusionAdd');
    };

    $scope.getList = function() {
        var url = 'app/phcexclusion/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRphcExclusionBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lRphcExclusionBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

    $scope.editRow = function(id) {
        console.log("ID::" + id)
        $state.go('app.master.phc.phcExclusionEdit', {
            id : id
        });
    };
    
    $scope.excel=function(){
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="ExportExcel"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.ifilename="ExportExcel"+day+""+mon+""+yr+""+n+""+s+""+ms;
        $http.post('app/phcexclusion/excelexport',$scope.ifilename).success(function(data) {
           
            $('#exportsXl').remove();
            $('.excelexp').append('<div id="exportsXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportsXl').append(file);
            $("#tbExcelExport").bind('click', function () {
            
             });
            $('#tbExcelExport').simulateClick('click');
        }).error(function(data) {
          
            logger.logError("Error Please Try Again");
        });
    }
    $.fn.simulateClick = function() {
        return this.each(function() {
    if('createEvent' in document) {
        var doc = this.ownerDocument,
            evt = doc.createEvent('MouseEvents');
        evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
        this.dispatchEvent(evt);
    } else {
        this.click(); // IE
    }
    });
    }
    $scope.deleteRow = function(id, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/phcexclusion/delete';
            $http({
                method : 'post',
                url : myURL,
                data : id,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

});

app.controller('phcExclusionAddCtrl', function($scope, $stateParams, $controller, $window, $filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $injector, $timeout, $stateParams, validationService, toaster) {
    $scope.vesselList = [];
    $scope.sectorList = [];

    $scope.phcExclusion = {
        id : '',
        sId : '',
        mloId : '',
        edit : false,
        slotshortName : '',
        vesselName : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        vesselCode : '',
        voyageId : '',
        mloName : '',
        validFrom : '',
        validTo : '',
        mloCode : '',
        mloshtname : '',
        fromDate : '',
        vessellist : [],
        inclusionPortList : [],
        inclusionList : [],
        toDate : ''

    };
    $scope.portList = [];
    $scope.phcexclusionList = function() {
        var exc = {
            exclusionDtlId : '',
            vesselCode : '',
            voyageId : [],
            voyageList:[]
        };
        $scope.phcExclusion.inclusionList.push(exc);
    }
    $scope.phcexclusionList();

    $scope.phcexclusionAdd = function() {
        var exc = {
                exclusionDtlId : '',
                vesselCode : '',
                voyageId : [],

            };
        $scope.phcExclusion.inclusionList.push(exc);
    }
    
    $scope.dateValidation = function(){
        var dateCheck=false;
        if($scope.phcExclusion.fromDate!='' && $scope.phcExclusion.fromDate!=undefined && $scope.phcExclusion.toDate!='' & $scope.phcExclusion.toDate!=undefined){
            if (Date.parse($scope.phcExclusion.toDate) <= Date.parse($scope.phcExclusion.fromDate)) {
                logger.logError("Please check the date!");
            }else{
                dateCheck=true;
            }
        }else{
            logger.logError("Please enter date!");
        }
        return dateCheck;
    }
    
    var d1 = Date.parse("11/07/2017");
    var d2 = Date.parse("11/07/2017");
    if (d1 < d2) {
        
    }
    

        $scope.update = function(phcExclusion) {
        $scope.phcExclusion.fromDate = $('#fromDate').val();
        $scope.phcExclusion.toDate = $('#toDate').val();
        var updateRowData = phcExclusion;
        if ($scope.phcExclusion.sectorName != '' && $scope.phcExclusion.sectorName != undefined) {
            if ($scope.phcExclusion.mloshtname != '' && $scope.phcExclusion.mloshtname != undefined) {
                if ($scope.dateValidation()) {
                    $http.post('app/phcexclusion/update', updateRowData).success(function(datas) {
                        if (datas.success == true) {
                            logger.logSuccess("Data Updated Successfully");
                            $state.go('app.master.phc.phcExclusion');
                        } else {
                            logger.logError(datas.message);
                            logger.logError("Not Updated!");
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }
            } else {
                logger.logError("Please select customer");
            }
        } else {
            logger.logError("Please select sector");
        }
    }
    
    $scope.phcexclusionRemove = function() {
        $scope.phcexclusionRow = [];
        angular.forEach($scope.phcExclusion.inclusionList, function(exc, index) {
            var check = exc.id;
            if (check == undefined || check == "") {
                $scope.phcexclusionRow.push(exc);
            } else {

            }
        });
        $scope.phcExclusion.inclusionList = $scope.phcexclusionRow;
    };
    
    $scope.submit = function(phcExclusion, phcExcAddForm) {
        if (phcExclusion.edit == true) {
            $scope.update(phcExclusion);
        } else {
            $scope.save($scope.phcExclusion, $scope.phcExcAddForm);
        }
    };

    $scope.getDropdownValues = function() {
//
//        $http.get('app/commonUtility/getVesselList').success(function(datas) {
//            $scope.vesselList = datas;
//        }).error(function(datas) {
//        });
//        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
//            $scope.voyageList = datas;
//        }).error(function(datas) {
//        });
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;

        });
        $http.post('invoiceGenerate/listService').success(function(datas) {
            $scope.sectorList = datas.lInvoiceGenarateService;
        }).error(function(datas) {
        });
    }
    $scope.getDropdownValues();
    
    $scope.$watch('phcExclusion.sectorName', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var url = 'app/commonUtility/getSectorVessel?sectorCode=' + newValue;
            $scope.vesselist = [];
            $http.post(url).success(function(data) {
                $scope.vesselList = data;
                $scope.phcExclusion.inclusionList=[];
            });
        } else {
            $scope.vesselList = $scope.tempvesselist;
        }
    });

    $scope.$watch('phcExclusion.mloshtname', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/phcexclusion/portSeqList?',newValue).success(function(datas) {
                $scope.portList = datas.portSeqList;
            }).error(function(datas) {
            });
        } else {
        }
    });
    
    $scope.clearData = function(obj, name) {
        $scope.phcExclusion[name] = '';
        $('#' + obj).find('input').focus();
    }
    $scope.clearData1 = function(obj, name) {
        $scope.phcExclusion[name] = '';
        $('#' + obj).find('input').focus();
    }
    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })

    

    /***************************************************************************
     * save and update functionality
     * ******************************************************************************
     */
    
    
    $scope.save = function(phcExclusion, phcExcAddForm) {
        debugger;
        $scope.phcExclusion.fromDate = $('#fromDate').val();
        $scope.phcExclusion.toDate = $('#toDate').val();

        var addRowData = phcExclusion;
        if($scope.phcExclusion.sectorName!='' && $scope.phcExclusion.sectorName!=undefined){
            if($scope.phcExclusion.mloshtname!='' && $scope.phcExclusion.mloshtname!=undefined){
                if ($scope.dateValidation()) {
                    $http.post('app/phcexclusion/add', addRowData).success(function(result) {
                        if (result.success) {
                            logger.logSuccess("Saved successfully!");
                            $state.go('app.master.phc.phcExclusion');
                        } else {
                            logger.logError(result.message);
                            logger.logError("Not Saved!");
                        }
                    }).error(function(result) {
                        console.log("data" + result);
                    });
                }
        }else{
            logger.logError("Please select customer");
        }
    }else{
        logger.logError("Please select sector");
    }
    }
    
    $scope.edit = false;
    var id = $stateParams.id;
    console.log(" ID ::: " + id);
    if (id == undefined) {
        var mloshtname = $scope.phcExclusion.mloshtname;
        var sectorName = $scope.phcExclusion.sectorName;
        var fromDate = $scope.phcExclusion.fromDate;
        var toDate = $scope.phcExclusion.toDate;
        $scope.phcExclusion.edit = false;
    } else {
        $http.post('app/phcexclusion/edit?', id).success(function(result) {

            if (result.edit == false) {
                logger.logError("Please Try Again");
            } else {
                console.log("Editing result :::::::::::::::::viewwwwwwwwwwww::::::::::::::::::::::::   ");
                console.log(result);
                $timeout(function() {
                    $scope.phcExclusion.inclusionList = result.inclusionList;
                    $scope.phcExclusion.inclusionPortList = result.inclusionPortList;
                }, 1000);
                $scope.phcExclusion.id = result.id;
                $scope.phcExclusion.mloshtname = result.mlo;
                $scope.phcExclusion.sectorName = result.sectorId;
                $scope.phcExclusion.fromDate = result.fromDate;
                $scope.phcExclusion.toDate = result.toDate;
                $scope.phcExclusion.edit = true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    $scope.cancel = function() {
        $state.go('app.master.phc.phcExclusion');
    };
});

app.controller('tableCtrl', function($scope, $http, $filter, logger) {
    
    $scope.$watch('phcExclusion.inclusionList[trIndex].vesselCode', function(newValue, oldValue) {
        if((oldValue!=''||oldValue!=undefined)&&(newValue != '' && newValue != undefined)&&(newValue!=oldValue)){
            $scope.phcExclusion.inclusionList[$scope.trIndex].voyageId=[];
        }
        if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getVoyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.phcExclusion.inclusionList[$scope.trIndex].voyageList = datas;
            });
        }
    });
    
});
