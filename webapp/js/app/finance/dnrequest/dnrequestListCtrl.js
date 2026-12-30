
app.controller('dnrequestCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    
   
    $scope.rowCollection = [];
    $scope.offsetCount = 0;
    $scope.limitCount = 10;
    $scope.itemsByPage = 150;
    $scope.showExcel = true;
    $scope.hideEditIcon = true;
    
    //add
    $scope.add = function() {
        $state.go('app.finance.transaction.dnrequest.add');
    };

    //list
    $http.post('app/dnRequest/listCNInvoice').success(function(data) {
        if (data.success) {
            $scope.rowCollection = data.lCorgList;
        } else {
            logger.logError("Error Please Try Again");
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    //getUserId
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    
    //get excel
    $scope.excel = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();

        $scope.filename = "DNRequest" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xls";

        $http.post('app/dnRequest/excelexport', "CNRequest" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms).success(function(data) {

            $('#exportsXl').remove();
            $('.excel').append('<div id="exportsXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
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
    
    
    //reject
    $scope.rejectRow = function(cnReq) {

        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to reject the CN Request?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) {
            $http.post('app/dnRequest/reject', cnReq).success(function(data) {

                if (data == true) {
                    logger.logSuccess("CN Rejected Successfully");
                    $http.post('app/dnRequest/listCNInvoice').success(function(data) {
                        if (data.success) {
                            $scope.rowCollection = data.lCorgList;
                        } else {
                            logger.logError("Error Please Try Again");
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        });

    }

    
    //delete
    $scope.deleteRow = function(cnReq) {

        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to delete the CN Request?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) {
            $http.post('app/dnRequest/delete', cnReq).success(function(data) {

                if (data == true) {
                    logger.logSuccess("CN deleted Successfully");
                    $http.post('app/dnRequest/listCNInvoice').success(function(data) {
                        if (data.success) {
                            $scope.rowCollection = data.lCorgList;
                        } else {
                            logger.logError("Error Please Try Again");
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        });

    }
    
    //view
    $scope.view = function(cnReq) {
        $location.path('/finance/transaction/dnrequest/view/' + cnReq);
    }

    //approve
    $scope.approveRow = function(cnReq) {
        $location.path('/finance/transaction/dnrequest/approval/' + cnReq);
    }

    //edit Row
    $scope.editRow = function(cnReq) {
        $location.path('/finance/transaction/dnrequest/edit/' + cnReq);
    }

});
