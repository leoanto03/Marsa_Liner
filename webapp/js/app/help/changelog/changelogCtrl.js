'use strict';

app.controller('changeLogListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {

    $scope.quotation = [];
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.mlomaster = [];
    $scope.sectorList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.polList = [];
    $scope.podList = [];

    $scope.moduleList = [];

    $scope.changelog = {
        module : '',
        date1 : '',
        release : ''
    };
    $scope.reset = function() {
        $scope.changelog = {
            module : '',
            date1 : '',
            release : ''
        };
        $scope.getTranslationList();
    }

    $http.get('app/usermaster/usercompanymodulelist').success(function(datas) {
        $scope.moduleList = datas.lModuleMasterBean;
        console.log($scope.moduleList);
    });

    $('#date1from').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })

    $('#releaseOn').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })

    $("#date1from").on("dp.change", function(e) {
        $scope.changelog.date1 = $('#date1').val();
    });

    $("#releaseOn").on("dp.change", function(e) {
        $scope.changelog.release = $('#release').val();
    });

    $scope.getTranslationListUtil = function(limit, offset) {
        // var url = 'app/deadFreightQuotation/list?limit=' + limit + '&offset='
        // + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lFeederChangeBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lFeederChangeBean);

        }
    };

    /** ******** Search ******** */

    $scope.searchSearch = function(changelog) {
        $scope.searchObject = {
                module : '',
                date1 : '',
                release : ''
        };

        /*
         * quotation.validFrom = $('#validFrom').val(); quotation.validTo =
         * $('#validTo').val();
         */

        $scope.rowCollection = [];

        if (changelog.module != '' && changelog.module != null)
            $scope.searchObject.module = changelog.module;

        if (changelog.date1 != '' && changelog.date1 != null)
            $scope.searchObject.date1 = changelog.date1;

        if (changelog.release != '' && changelog.release != null)
            $scope.searchObject.release= changelog.release;


        console.log($scope.searchObject);
        $http.post('app/feederhelp/searchChangeLog', $scope.searchObject).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    /** ******** List ******** */

    $scope.getTranslationList = function() {
        console.log('inside');
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        var start = new Date().getTime();
        var url = 'app/feederhelp/changeLogList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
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
    };

    $scope.getTranslationList();

    /** ******** Delete ******** */

    $scope.deleteRow = function(refNo, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/feederhelp/deleteChangeLog';
            $http({
                url : myURL,
                data : refNo,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.result = [];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.refNo != refNo) {
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection = $scope.result;

                    logger.logSuccess("Change Log Deleted Successfully");
                } else {
                    logger.logError("Error in Delete Ref.!");
                }
            }).error(function(data) {
                logger.logError("Error in Delete Ref.!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.addMode = false;
    $scope.add = function() {

        $location.path("/help/changeLog/add");

    };

    $scope.editRowBtn = function(refNo) {
        $location.path("/help/changeLog/edit/" + refNo);
    }

});

app.controller('changeLogAddCtrl', function($scope, $state, $stateParams, validationService, toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService) {   
    $scope.rowList = [];
    $scope.displayedCollection = [];

    $scope.changelog = {
        date1 : '',
        module : '',
        reference : '',
        description : '',
        release : ''
    }

    $scope.listShow = false;

    $scope.moduleList = [];

    $http.get('app/usermaster/usercompanymodulelist').success(function(datas) {
        $scope.moduleList = datas.lModuleMasterBean;
        console.log($scope.moduleList);
    });

  
    // Datepicker
    $('#date1from').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })

    $('#releaseOn').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })

    $("#date1from").on("dp.change", function(e) {
        $scope.changelog.date1 = $('#date1').val();
    });

    $("#releaseOn").on("dp.change", function(e) {
        $scope.changelog.release = $('#release').val();
    });

    $scope.sectorList = [];
    var bean = [];
    $scope.editdata = function() {
        $scope.edit = true;

        $http.post('app/feederhelp/editChangeLog', $scope.id).success(function(datas) {
            $scope.changelog = datas.lFeederChangeBean[0];

            $scope.filePathdata = datas.lFeederChangeBean[0].filePath;
            $scope.changelog = {
                refNo : $scope.changelog.refNo,
                date1 : $scope.changelog.date1,
                module : $scope.changelog.module,
                reference : $scope.changelog.reference,
                description : $scope.changelog.description,
                release : $scope.changelog.release,           
            }
            
            angular.forEach(datas.lFeederChangeBean[0].lBean, function(value, index) {

                var dummy = value.fileName;

                $scope.files.push(dummy);

            });
            var dum = [];
            for (var i = 0; i < $scope.files.length; i++) {
                var subString = "/";
                if ($scope.files[i].indexOf(subString) !== -1) {

                    if ($scope.files[i].indexOf(subString) !== -1) {
                        var val = $scope.files[i].split("/");
                        var value = val[6];
                        dum.push(value);
                    } else {
                        var val = $scope.files[i].split("\\");
                        value = val[6];
                        dum.push(value);
                    }
                } else {

                    if ($scope.files[i].indexOf(subString) !== -1) {
                        var val = $scope.files[i].split("/");
                        var value = val[0];
                        dum.push(value);
                    } else {
                        var val = $scope.files[i].split("\\");
                        value = val[0];
                        dum.push(value);
                    }
                }

            }
            $scope.changelog.files = dum;
            bean.push($scope.changelog.files);

        }).error(function(data) {

        });

    }

    $scope.getOptionId = function(option) {
        return option.id;
    };

   

    $scope.functiondata = function() {
        $scope.id = $stateParams.refNo;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editdata();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            //$scope.dropdownvalue();
        }
    }
    $scope.functiondata();
    $scope.save = function() {

        if (new validationService().checkFormValidity($scope.changeLogForm)) {

            var changelog = $scope.changelog;

            /*
             * angular.forEach($scope.quotation.chargesDetails, function(row,
             * index) { var gtdata = JSON.stringify($("#handson" +
             * index).handsontable("getData")); var gtJSON = JSON.parse(gtdata);
             * row.handson = gtJSON;
             * 
             * var gtdataweight = JSON.stringify($("#handsonweight" +
             * index).handsontable("getData")); var gtJSONweight =
             * JSON.parse(gtdataweight); row.handsonweight = gtJSONweight;
             * 
             * });
             */

            console.log($scope.changelog);
            $http.post('app/feederhelp/saveChangeLog', $scope.changelog).success(function(data) {
                if (data.success == true) {

                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {

                            var quotationNo = data.lFeederChangeBean[0].refNo;

                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("bookingrefNo", quotationNo);

                            $.ajax({
                                type : "POST",
                                url : "app/feederhelp/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                  //  $state.reload();
                                }
                            });
                        });

                    }

                    logger.logSuccess("Data Saved Successfully");
                    $scope.listShow = true;


                     $state.go('app.help.changeLog.list');
                    // $location.path('/deadFreightQuotation/view/' +
                    // data.lQuotationBean[0].quotationNo);

                } else {
                    logger.logError("Error in Save!");
                }
                console.log(data)

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.changeLogForm.$validationSummary), 555000, 'trustedHtml');
        }

    }
    var frmData = new FormData();
    var filepaths;
    var dataFiles;
    $scope.update = function(bookingRefForm, bookingref) {
        var bookingref = $scope.changelog;
        if (new validationService().checkFormValidity($scope.changeLogForm)) {

            /*
             * angular.forEach($scope.quotation.chargesDetails, function(row,
             * index) { var gtdata = JSON.stringify($("#handson" +
             * index).handsontable("getData")); var gtJSON = JSON.parse(gtdata);
             * row.handson = gtJSON;
             * 
             * var gtdataweight = JSON.stringify($("#handsonweight" +
             * index).handsontable("getData")); var gtJSONweight =
             * JSON.parse(gtdataweight); row.handsonweight = gtJSONweight;
             * 
             * });
             */

            $scope.changelog.refNo = $stateParams.refNo;

            $http.post('app/feederhelp/updateChangeLog', $scope.changelog).success(function(data) {

                console.log(data)
                if (data.success == true) {

                    if ($scope.files.length > 0) {

                        for (var i = 0; i < $scope.files.length; i++) {
                            var quotationNo = $scope.changelog.refNo;
                            if ($scope.files[i].name != null) {
                                dataFiles = $scope.files[i];
                                filepaths = $scope.changelog.files[i];
                                frmData.append("file", dataFiles);
                                frmData.append("bookingrefNo", quotationNo);
                                frmData.append("titlePath", filepaths);
                            } else {
                                filepaths = $scope.changelog.files[i];
                                frmData.append("titlePath", filepaths);
                                frmData.append("bookingrefNo", quotationNo);

                            }
                        }

                        $.ajax({
                            type : "POST",
                            url : "app/feederhelp/updateuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                                $state.reload();
                            }
                        });
                    }

                    logger.logSuccess("Data Updated Successfully");
                    $state.go('app.help.changeLog.list');
                    // $location.path('/deadFreightQuotation/view/' +
                    // data.lQuotationBean[0].quotationNo);
                } else {
                    logger.logError(data.message);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.changeLogForm.$validationSummary), 555000, 'trustedHtml');
        }

    }
     


    $scope.cancel = function() {
        $location.path("/help/changeLog/list");

    };

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];

    $scope.changelog.files = [];
    $scope.adduploadfiles = function() {
        debugger
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.changelog.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + "same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.changelog.files.push($scope.excelfile.name);

        }

    }

    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfiles1 = [];
        $scope.tempfiles2 = [];
        $scope.delete1 = [];
        $scope.add1 = [];

        $scope.tempfiles = $scope.changelog.files;

        for (var i = 0; i < $scope.tempfiles.length; i++) {
            if (filename == $scope.tempfiles[i]) {

                $scope.delete1.push($scope.tempfiles[i]);
                $scope.delete1 = [];

            } else {

                $scope.add1.push($scope.tempfiles[i]);

            }
            $scope.changelog.files = $scope.delete1;
            $scope.changelog.files = $scope.add1;

        }

    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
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

app.controller('changeLogViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {



    var quotation = $stateParams.refNo;

    $scope.changelog = {
            date1 : '',
            module : '',
            reference : '',
            description : '',
            release : ''
        }

        $scope.listShow = false;

        $scope.moduleList = [];

        $http.get('app/usermaster/usercompanymodulelist').success(function(datas) {
            $scope.moduleList = datas.lModuleMasterBean;
            console.log($scope.moduleList);
        });

        
    $scope.files = [];
    var bean = [];
    
    $http.post('app/feederhelp/editChangeLog', quotation).success(function(datas) {
        $scope.changelog = datas.lFeederChangeBean[0];

        $scope.filePathdata = datas.lFeederChangeBean[0].filePath;
        $scope.changelog = {
            refNo : $scope.changelog.refNo,
            date1 : $scope.changelog.date1,
            module : $scope.changelog.module,
            moduleName : $scope.changelog.moduleName,
            reference : $scope.changelog.reference,
            description : $scope.changelog.description,
            release : $scope.changelog.release,           
        }
        
        angular.forEach(datas.lFeederChangeBean[0].lBean, function(value, index) {

            var dummy = value.fileName;

            $scope.files.push(dummy);

        });
        var dum = [];
        for (var i = 0; i < $scope.files.length; i++) {
            var subString = "/";
            if ($scope.files[i].indexOf(subString) !== -1) {

                if ($scope.files[i].indexOf(subString) !== -1) {
                    var val = $scope.files[i].split("/");
                    var value = val[6];
                    dum.push(value);
                } else {
                    var val = $scope.files[i].split("\\");
                    value = val[6];
                    dum.push(value);
                }
            } else {

                if ($scope.files[i].indexOf(subString) !== -1) {
                    var val = $scope.files[i].split("/");
                    var value = val[0];
                    dum.push(value);
                } else {
                    var val = $scope.files[i].split("\\");
                    value = val[0];
                    dum.push(value);
                }
            }

        }
        $scope.changelog.files = dum;
        bean.push($scope.changelog.files);

    }).error(function(data) {
        log.logError("Error please try again");
    });

    $scope.cancel = function() {
        $location.path("/help/changeLog/list");

    };

    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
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

