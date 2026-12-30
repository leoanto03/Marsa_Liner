'use strict';
app.controller('PortTariffListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {
    $scope.getDropdownvalue = function() {

        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.port = datas;
        }).error(function(data) {

        });
        $http.get('app/portTariff/chargeType').success(function(datas) {
            $scope.chargeType = datas.lPortTariffBean;
        }).error(function(data) {

        });
    }
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    $scope.getDropdownvalue();
    $scope.porttariff = {
        validFrom : '',
        validTo : '',
        port : '',
        copyPort : '',
        chargeType : '',

    };
    $scope.copy = function(porttariff) {
        $scope.searchObject = {
            validFrom : '',
            validTo : '',
            port : '',
            copyPort : '',
            chargeType : '',

        };
        if (porttariff == undefined) {
            logger.logError("Please select port and copy port");
            return false;
        }
        if (porttariff.port != '' && porttariff.port != null && porttariff.port != undefined && porttariff.copyPort != '' && porttariff.copyPort != null && porttariff.copyPort != undefined) {
            $scope.searchObject.port = porttariff.port.portCode;
            $scope.searchObject.copyPort = porttariff.copyPort.portCode;

            $http.post('app/portTariff/copy', $scope.searchObject).success(function(data) {
                if (data == true) {

                    logger.logSuccess("Copied Successfully");
                } else {
                    logger.logSuccess("Error in Copy Port!");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            logger.logError("Please select port and copy port");
        }

    }

	$scope.startsWith = function(viewValue) {
	  return function(item) {
	    return item.chargesname.toLowerCase().indexOf(viewValue.toLowerCase()) === 0;
	  };
	};
	
    $scope.search = function(porttariff) {
        $scope.searchObject = {
            validFrom : '',
            validTo : '',
            port : '',
            copyPort : '',
            chargeType : '',

        };
        $scope.rowCollection = [];
        porttariff.validTo = $('#validTo').val();
        porttariff.validFrom = $('#validFrom').val();
        if (porttariff.chargeType != '' && porttariff.chargeType != null)
            $scope.searchObject.chargeType = porttariff.chargeType.chargesname;

        if (porttariff.port != '' && porttariff.port != null)
            $scope.searchObject.port = porttariff.port.portCode;

        if (porttariff.validTo != '' && porttariff.validTo != null)
            $scope.searchObject.validTo = $filter('date')(porttariff.validTo, 'dd/MM/yyyy');

        if (porttariff.validFrom != '' && porttariff.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(porttariff.validFrom, 'dd/MM/yyyy');

        console.log($scope.searchObject);
        $http.post('app/portTariff/search', $scope.searchObject).success(function(data) {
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

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lPortTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lPortTariffBean);

        }
    };
    $scope.viewRowBtn = function(id) {
        $location.path('/portTariffList/view/' + id);

    }
    $scope.editRowBtn = function(id) {
        $location.path('/portTariffList/edit/' + id);

    }
    $scope.addPortTariff = function() {
        $location.path('/portTariffList/add');

    }
    $scope.deleteRow = function(id, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portTariff/deletePortTariff';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Port Tariff Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Port Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Tariff!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

});

app.controller('PortTariffModalInstanceCtrl', [ '$scope', 'logger','$modalInstance', 'chargetype', '$http','$state', function($scope,logger, $modalInstance, chargetype, $http,$state) {

    $scope.input = {};
    $scope.input.active = true;
    $scope.exist = false;
    $scope.ok = function() {
        if ($scope.exist == true) {

        } else {

            $scope.checkChargeType();
            if($scope.input.chargetypenew!=undefined && $scope.input.chargetypenew!=null && $scope.input.chargetypenew!=''){
            $http.post('app/portTariff/insertChargeType', $scope.input).success(function(datas) {
                console.log(datas.success);
                if (datas.success == true) {
                    
                    logger.logSuccess("Charge Type added successfully");
                    chargetype.push(chargetype[chargetype.length - 1]);
                    chargetype[chargetype.length - 1].chargescode = datas.code;
                    chargetype[chargetype.length - 1].chargesname = $scope.input.chargetype;
                    
                    $state.reload();

                } else {
                    $scope.exist = false;
                }

            }).error(function(data) {

            });
            $modalInstance.close();
        }else{
            logger.logError("Please enter charge name!!");
        }
        }

    };

    $scope.cancel = function() {
        $modalInstance.dismiss('cancel');
    };
    $scope.checkChargeType = function() {
        if($scope.input.chargetypenew!=undefined && $scope.input.chargetypenew!=null && $scope.input.chargetypenew!=''){
        var chargetype = $scope.input.chargetypenew;
        $http.post('app/portTariff/checkChargeType', chargetype).success(function(datas) {
            console.log(datas.success);
            if (datas.success == true) {
                $scope.exist = true;
            } else {
                $scope.exist = false;
            }

        }).error(function(data) {

        });
        }
    };

} ]);
app.controller('PortTariffAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $timeout) {
    $scope.port = [];
    $scope.chargeType = [];
    $scope.currency = [];
    $scope.slabOn = [];
    $scope.handsondata = [];
    $scope.slabhandson = [];
    $scope.edit = false;
    $scope.porttariff = {
        chargeType : '',
        currency : '',
        directCalc : "",
        displayOrder : "",
        port : "",
        slab : "",
        serviceTax : "N",
        validFrom : new Date(),
        validTo : new Date(),      
        rebate:"N"
    };

    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; //January is 0!

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.porttariff.validFrom = today;
    
    ////////////////////////////////////////////////
    
        $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; //January is 0!

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.porttariff.validTo = today;
    
    ////////////////////////////////////////////////

    //   $('#validFrom').val(date);

    $scope.calcutetype = 'flat';

    $scope.getDropdownvalue = function() {

        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.port = datas;
        }).error(function(data) {

        });

        $http.get('app/portTariff/dropdown').success(function(datas) {
            if (datas.success) {
                var ldata = datas.ldata;
                $scope.chargeType = ldata[0].chargeType
                $scope.currency = ldata[0].currency
                $scope.slabOn = ldata[0].slabOn
            }
            $scope.handsondata = [ {
                slabon1 : '',
                from : 0.0,
                to : 1000000.0,
                chargeunit : 0.0,
                operation : '',
                slabon2 : '',
                operation2 : '',
                slabon3 : '',
                minimumvalue:0
            } ];
            $scope.handsonFlatdata = [ {
                chargeunit : '',
                operation1 : '',
                slabon1 : '',
                operation2 : '',
                slabon2 : ''
            } ];

            hideActiveFlatPapers($scope.handsonFlatdata)
            hideActivePapers($scope.handsondata);
            $scope.handsondataIncreament = [ {
                slabon1 : '',
                from : 0.0,
                to : 1000000.0,
                chargeunit : 0.0,
                operation1 : '',
                slabon2 : '',
            } ];
            hideActiveIncreamentPapers($scope.handsondataIncreament);

        }).error(function(data) {

        });

    }

    $scope.items = [ 'item1', 'item2', 'item3' ];

    $scope.animationsEnabled = true;

    $scope.addChargeType = function(size) {

        var modalInstance = $modal.open({
            animation : $scope.animationsEnabled,
            templateUrl : 'myModalContent.html',
            controller : 'PortTariffModalInstanceCtrl',
            size : size,
            resolve : {
                chargetype : function() {
                    return $scope.chargeType;
                }
            }
        });

        modalInstance.result.then(function(selectedItem) {
            $scope.selected = selectedItem;
        }, function() {
            $log.info('Modal dismissed at: ' + new Date());
        });
    };

    $scope.addPortTariff = function() {
        $location.path('/portTariffList/add');

    }
	
	$scope.startsWith = function(viewValue) {
	  return function(item) {
	    return item.chargesname.toLowerCase().indexOf(viewValue.toLowerCase()) === 0;
	  };
	};
	
    $scope.getDropdownvalue();

    $scope.onSubmit = function(porttariff) {

        $scope.searchObject = {
            chargeType : '',
            port : '',
            validTo : '',
            validFrom : '',
            directCalc : '0',
            displayOrder : '0',
            calcutetype : $scope.calcutetype,
            detailData : [],
            rebate:'N'
        }

        $scope.data = [];
        if ($scope.calcutetype == 'slab') {

            $scope.data = $('#handsonslab').handsontable("getData")

        } else if ($scope.calcutetype == 'flat') {
            $scope.data = $('#handsonflat').handsontable("getData");

        } else if ($scope.calcutetype == 'increamental') {
            $scope.data = $('#handsonIncreamentslab').handsontable("getData");

        }
        porttariff.validFrom = $('#validFrom').val();
        porttariff.validTo = $('#validTo').val();
        console.log($scope.data);
        var s1 = "";
        $scope.validated = true;
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];
        if (porttariff.port.portCode == undefined || porttariff.port.portCode == '') {
            s1 += "<li>Port!</li>";
            error.push('Port');
        }
        if (porttariff.currency.currency == undefined || porttariff.currency.currency == '') {
            s1 += "<li>Currency!</li>";
            error.push('Port');
        }
        if (porttariff.chargeType.chargesname == undefined || porttariff.chargeType.chargesname == '') {
            s1 += "<li>Charge Type!</li>";
            error.push('Port');
        }
        if (error.length >= 1) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        }

        if (error.length == 0) {

            var handson = [];
            if (porttariff.chargeType != '' && porttariff.chargeType != null)
                $scope.searchObject.chargeType = porttariff.chargeType.chargesname;

            if (porttariff.port != '' && porttariff.port != null)
                $scope.searchObject.port = porttariff.port.portCode;

            if (porttariff.currency != '' && porttariff.currency != null)
                $scope.searchObject.currency = porttariff.currency.currency;

            if (porttariff.validFrom != '' && porttariff.validFrom != null)
                $scope.searchObject.validFrom = $filter('date')(porttariff.validFrom, 'dd/MM/yyyy');

            if (porttariff.validTo != '' && porttariff.validTo != null)
                $scope.searchObject.validTo = $filter('date')(porttariff.validTo, 'dd/MM/yyyy');

            if (porttariff.directCalc != '' && porttariff.directCalc != null)
                $scope.searchObject.directCalc = porttariff.directCalc;

            if (porttariff.displayOrder != '' && porttariff.displayOrder != null) {
                $scope.searchObject.displayOrder = porttariff.displayOrder;
			} else {
				$scope.searchObject.displayOrder = '-1';
			}
            
            
            

            $scope.searchObject.detailData = $scope.data;

            var from = porttariff.validFrom.split("/");
            var date1 = new Date(from[2], from[1] - 1, from[0]);

            var date2 = new Date();
            var diff = 0;
            if (date1 > date2) {
                diff = date1.getTime() - date2.getTime();
            } else {
                diff = date2.getTime() - date1.getTime();
            }
/////////////////////////////////////////////////////////////////////////
            var from = porttariff.validTo.split("/");
            var date1 = new Date(from[2], from[1] - 1, from[0]);

            var date2 = new Date();
            var diff = 0;
            if (date1 > date2) {
                diff = date1.getTime() - date2.getTime();
            } else {
                diff = date2.getTime() - date1.getTime();
            }
///////////////////////////////////////////////////////////////////////////
            $scope.searchObject.serviceTax = porttariff.serviceTax;
            $scope.searchObject.rebate = porttariff.rebate;
            
            var days = Math.abs(diff / (1000 * 60 * 60 * 24));
            //   if(days<90){
            $http.post('app/portTariff/save', $scope.searchObject).success(function(data) {
                if (data.success == true) {
                    $scope.calcutetype = 'flat';
                    $scope.handsondata = [ {
                        slabon1 : '',
                        from : 0.0,
                        to : 1000000.0,
                        chargeunit : 0.0,
                        operation : '',
                        slabon2 : '',
                        operation2 : '',
                        slabon3 : '',
                        minimumvalue:0.0
                    } ];
                    $scope.handsonFlatdata = [ {
                        chargeunit : 0.0,
                        operation1 : '',
                        slabon1 : '',
                        operation2 : '',
                        slabon2 : ''
                    } ];
                    $scope.handsondataIncreament = [ {
                        slabon1 : '',
                        from : 0.0,
                        to : 1000000.0,
                        chargeunit : 0.0,
                        operation1 : '',
                        slabon2 : '',
                    } ];
                    hideActiveIncreamentPapers($scope.handsondataIncreament);
                    hideActiveFlatPapers($scope.handsonFlatdata)
                    hideActivePapers($scope.handsondata);
                    $scope.search(porttariff.port.portCode);
                    $scope.slabhandson = [];
                    $scope.porttariff = {
                        chargeType : '',
                        currency : '',
                        directCalc : "",
                        displayOrder : "",
                        port : porttariff.port,
                        slab : "",
                        serviceTax : 'N',
                        validFrom : today,
                        validTo : today,
                        rebate:'N'
                    };
                    logger.logSuccess("Data Saved Successfully");
                } else {
					if(data.message) {
						logger.logError(data.message);
					} else {
						logger.logSuccess("Error Please Try Again!");
					}
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            /* }else{
                 logger.logError("From date should not be less 90 days");
             }*/

        }
    }
    $scope.onSelectPort = function($item, $model, $label) {
        $scope.search($item.portCode);

    };

    $scope.addslobOn = function(porttariff) {
        var filtereslab = [];
        if (porttariff.slab.slabCode != undefined && porttariff.slab.slabCode != "") {
            filtereslab = $filter('filter')($scope.slabhandson, {
                slabCode : porttariff.slab.slabCode
            });
        }

        if (porttariff.slab.slabCode == undefined || porttariff.slab.slabCode == "") {
            logger.logError("Please select slab on");
            return false;
        } else if (filtereslab.length >= 1) {

            logger.logError("Please select other slab on");
            return false;
        } else {

            var slab = porttariff.slab;
            var incremental = porttariff.incremental;
            $scope.slabhandson.push(porttariff.slab);
            $scope.handsondata = [ {
                slabon : porttariff.slab.slabCode,
                increamental : incremental,
                from : 0.0,
                to : 1000000.0,
                chargeunit : 0.0,
                minimum : 0.0,
                isActive : false
            } ];

            hideActivePapers($scope.slabhandson.length - 1, $scope.handsondata);

            porttariff.slab = '';

        }
    }
    $scope.search = function(port) {
        $scope.searchObject = {
            validFrom : '',
            validTo : '',
            port : '',
            copyPort : '',
            chargeType : '',

        };
        $scope.rowCollection = [];

        if (port != '' && port != null)
            $scope.searchObject.port = port;

        console.log($scope.searchObject);
        $http.post('app/portTariff/view', $scope.searchObject).success(function(data) {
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

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lPortTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lPortTariffBean);

        }
    };

    $scope.cancel = function() {
        $location.path('/portTariffList/list');
    };

    //   var optionsList = [{id: 1, text: 'jsmith'}, {id: 2, text: 'wjones'}];

    function hideActivePapers(data) {

        var data = $scope.handsondata;
        var hot = $("#handsonslab").handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [/* "Use slab",*/"Slab On", "From", "To", "Charge Unit", "Operation", "Value On", "Operation", "Value On","Min Value" ],
            colWidths : [ 80, 80, 80, 80, 80, 80, 80, 80, 80 ],
            columns : [ /*{
                           "data" : "isActive",
                           "type" : "checkbox"
                       },{
                           "data" : "use",
                           "type" : 'dropdown',
                           "source" : ['YES','No'] ,
                          
                       },*/{

                /* editor: 'select2',
                 renderer: customDropdownRenderer,
                 width: '200px',
                 select2Options: { 
                      data: $scope.slabOn,
                      dropdownAutoWidth: true,                        
                      width: 'resolve'
                  }*/
                "data" : "slabon1",
                "type" : 'autocomplete',
                "source" : $scope.slabOn

            }, {
                "data" : "from",
                "format" : "0.0",
                "type" : "numeric",

            }, {
                "data" : "to",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "chargeunit",
                "format" : "0.0000",
                "type" : "numeric"
            }, {
                "data" : "operation",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon2",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
            /*  "data" : "directValue",
              "format" : "0.0000",
              "type" : "numeric"*/
            }, {
                "data" : "operation2",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon3",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
         
            }, {
                "data" : "minimumvalue",
                "format" : "0.0000",
                "type" : "numeric"
            }
              ],
            autoWrapRow : true,
            contextMenu : true,
            onSelection : function(row, col, row2, col2) {
                if (row != 0) {
                    $('#handsonslab').handsontable('setDataAtCell', row, 0, $("#handsonslab").handsontable("getData", row - 1, 0, row - 1, 0)[0][0], 'convert');
                    $('#handsonslab').handsontable('setDataAtCell', row, 1, $("#handsonslab").handsontable("getData", row - 1, 2, row - 1, 2)[0][0] + 1, 'convert');
                    if ($("#handsonslab").handsontable("getData", row, 2, row, 2)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 2, row, 2)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 2, 1000000, 'convert');

                    if ($("#handsonslab").handsontable("getData", row, 3, row, 3)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 3, row, 3)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 3, 0.0, 'convert');

                  //  if ($("#handsonslab").handsontable("getData", row, 4, row, 4)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 4, row, 4)[0][0] == null)
                      //  $('#handsonslab').handsontable('setDataAtCell', row, 4, $("#handsonslab").handsontable("getData", row - 1, 4, row - 1, 4)[0][0], 'convert');

                 //   if ($("#handsonslab").handsontable("getData", row, 5, row, 5)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 5, row, 5)[0][0] == null)
                       // $('#handsonslab').handsontable('setDataAtCell', row, 5, $("#handsonslab").handsontable("getData", row - 1, 5, row - 1, 5)[0][0], 'convert');

                  //  if ($("#handsonslab").handsontable("getData", row, 6, row, 6)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 6, row, 6)[0][0] == null)
                    //    $('#handsonslab').handsontable('setDataAtCell', row, 6, $("#handsonslab").handsontable("getData", row - 1, 6, row - 1, 6)[0][0], 'convert');

                  //  if ($("#handsonslab").handsontable("getData", row, 7, row, 7)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 7, row, 7)[0][0] == null)
                     //   $('#handsonslab').handsontable('setDataAtCell', row, 7, $("#handsonslab").handsontable("getData", row - 1, 7, row - 1, 7)[0][0], 'convert');
                }

            },
            afterChange : function(changes, source) {
                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                }
            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                /*   if (r >0 && (c === 1 || c === 0))
                       cellProperties.readOnly = true;
                 */

                return cellProperties;
            }

        });

    }
    function hideActiveIncreamentPapers(data) {

        var data = $scope.handsondata;
        var hot = $("#handsonIncreamentslab").handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [/* "Use slab",*/"Slab On", "From", "To", "Charge Unit","Operation", "Value On"],
            colWidths : [ 80, 80, 80, 80,80,80 ],
            columns : [ {

                "data" : "slabon1",
                "type" : 'autocomplete',
                "source" : $scope.slabOn

            }, {
                "data" : "from",
                "format" : "0.0",
                "type" : "numeric",

            }, {
                "data" : "to",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "chargeunit",
                "format" : "0.0000",
                "type" : "numeric"
            }, {
                "data" : "operation1",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon2",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
            
            } ],
            autoWrapRow : true,
            contextMenu : true,
            onSelection : function(row, col, row2, col2) {
                if (row != 0) {
                    $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 0, $("#handsonIncreamentslab").handsontable("getData", row - 1, 0, row - 1, 0)[0][0], 'convert');
                    $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 1, $("#handsonIncreamentslab").handsontable("getData", row - 1, 2, row - 1, 2)[0][0] + 1, 'convert');
                    if ($("#handsonIncreamentslab").handsontable("getData", row, 2, row, 2)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 2, row, 2)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 2, 1000000, 'convert');

                    if ($("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 3, 0.0, 'convert');

                    if ($("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 3, 0.0, 'convert');

                    if ($("#handsonIncreamentslab").handsontable("getData", row, 4, row, 4)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 4, row, 4)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 4, $("#handsonIncreamentslab").handsontable("getData", row - 1, 4, row - 1, 4)[0][0], 'convert');

                }

            },
            afterChange : function(changes, source) {
                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                }
            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                return cellProperties;
            }

        });

    }
    function customDropdownRenderer(instance, td, row, col, prop, value, cellProperties) {
        var selectedId;
        for (var index = 0; index < $scope.slabOn.length; index++) {
            if (value === $scope.slabOn[index].id) {
                selectedId = $scope.slabOn[index].id;
                console.log($scope.slabOn[index].text);
                arguments[5] = $scope.slabOn[index].text;
            }
        }
        console.log(arguments);
        Handsontable.TextCell.renderer.apply(this, arguments);

    }

    function hideActiveFlatPapers(data) {

        var hot = $("#handsonflat").handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 0,
            colHeaders : [ "Charge Unit", "Operation", "Value On", "Operation", "Value On" ],
            colWidths : [ 80, 80, 80, 80, 80 ],
            columns : [ {
                "data" : "chargeunit",
                "format" : "0.0000",
                "type" : "numeric"
            }, {
                "data" : "operation1",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon1",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
         
            }, {
                "data" : "operation2",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],
            }, {

               
                "data" : "slabon2",
                "type" : 'autocomplete',
                "source" : $scope.slabOn

            } ],
            autoWrapRow : true,
            contextMenu : true,
            onChange : function(changes, source) {
            },

            afterChange : function(changes, source) {
            },
            cells : function(r, c, prop) {
            }

        });

    }
    $scope.editRowBtn = function(id) {
        $location.path('/portTariffList/edit/' + id);

    };

    $scope.addCharge = function(index) {

        var griddata = [];
        var data = $("#handsonslab").handsontable("getData");
        data[0]['slabon'] = data[0][1];
        griddata.push(data[0]);
        angular.forEach(data, function(d, indx) {
            if (indx != 0) {
                var json = {};
                json['from'] = data[indx - 1].to + 1;
                json['to'] = data[indx - 1].to + 1000;
                json['chargeunit'] = data[indx].chargeunit;
                json['slabon'] = data[indx - 1][1];
                json['isActive'] = false;
                griddata.push(json);
            }

        });
        var json = {};
        json['from'] = data[data.length - 1].to + 1;
        json['to'] = data[data.length - 1].to + 1000;
        json['chargeunit'] = 0.0;
        json['isActive'] = false;
        json['slabon'] = data[data.length - 1].slabon;
        griddata.push(json);
        console.log(griddata);

        hideActivePapers(griddata);
    };

    $scope.deleteRow = function(id, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portTariff/deletePortTariff';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Port Tariff Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Port Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Tariff!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

});

app.controller('PortTariffEditCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $timeout, $stateParams, $state) {
    $scope.port = [];
    $scope.chargeType = [];
    $scope.currency = [];
    $scope.slabOn = [];
    $scope.handsondata = [];
    $scope.slabhandson = [];
    $scope.porttariff = {
		porttariffId :'',
        chargeType : '',
        currency : '',
        directCalc : "",
        displayOrder : "",
        port : "",
        slab : "",
        validFrom : new Date(),
        validTo : new Date(),
        
        serviceTax : "N",
        rebate:'N'
        
    };
    if ($stateParams.porttariffId) {
    $scope.porttariff.porttariffId = $stateParams.porttariffId;
    console.log("Assigned porttariffId:", $scope.porttariff.porttariffId);
} else {
    console.log("porttariffId is null or undefined");
}
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    
     $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })

    $scope.getDropdownvalue = function() {

        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.port = datas;
      

        $http.get('app/portTariff/dropdown').success(function(datas) {
            if (datas.success) {
                var ldata = datas.ldata;
                $scope.chargeType = ldata[0].chargeType
                $scope.currency = ldata[0].currency
                $scope.slabOn = ldata[0].slabOn
            }

            $http.post('app/portTariff/edit', $stateParams.porttariffId).success(function(datas) {
                console.log(datas.ldata);
                if (datas.success == true) {
                    var data = datas.ldata;
                    var header = data[0];
                    var details = data[0].slabhandson;
                   /* $scope.porttariff.porttariffId = $stateParams.porttariffId;*/
                    $scope.porttariff.displayOrder = header.displayOrder;
                    $scope.porttariff.directCalc = header.directCalc;
                    $scope.porttariff.serviceTax = header.serviceTax;
                    $scope.calcutetype = header.calcutetype;
                    
                    
                    $scope.porttariff.rebate = header.rebate; 

                    var obj = $filter('filter')($scope.port, {
                        portCode : header.port
                    });
                    $scope.porttariff.port = obj[0];
                    var obj = $filter('filter')($scope.chargeType, function(item) {
   						return item.chargesname === header.chargeType;
					});

                    $scope.porttariff.chargeType = obj[0];
                    var obj = $filter('filter')($scope.currency, {
                        currency : header.currency
                    });
                    $scope.porttariff.currency = obj[0];
                    $scope.search(header.port);

                    $scope.handsondata = [ {
                        slabon1 : '',
                        from : 0.0,
                        to : 1000000.0,
                        chargeunit : 0.0,
                        operation : '',
                        slabon2 : ''
                        
                    } ];
                    $scope.handsonFlatdata = [ {
                        chargeunit : 0.0,
                        operation1 : '',
                        slabon1 : '',
                        operation2 : '',
                        slabon2 : ''
                    } ];
                    $scope.handsondataIncreament = [ {
                        slabon1 : '',
                        from : 0.0,
                        to : 1000000.0,
                        chargeunit : 0.0,
                        operation1 : '',
                        slabon2 : '',
                    } ];
                    hideActiveIncreamentPapers($scope.handsondataIncreament);
                    hideActiveFlatPapers($scope.handsonFlatdata)
                    hideActivePapers($scope.handsondata);
                    if (header.calcutetype == 'slab') {

                        $("#handsonslab").handsontable("loadData", details);
                    } else if (header.calcutetype == 'flat') {
                        $("#handsonflat").handsontable("loadData", details);

                    } else if (header.calcutetype == 'increamental') {

                        $("#handsonIncreamentslab").handsontable("loadData", details);

                    }
                    $scope.porttariff.validFrom = header.validFrom;
                     $scope.porttariff.validTo = header.validTo;

                }

            }).error(function(data) {

            });
            
        }).error(function(data) {

        });

        }).error(function(data) {

        });

    }
    $scope.items = [ 'item1', 'item2', 'item3' ];

    $scope.animationsEnabled = true;

    $scope.addChargeType = function(size) {

        var modalInstance = $modal.open({
            animation : $scope.animationsEnabled,
            templateUrl : 'myModalContent.html',
            controller : 'PortTariffModalInstanceCtrl',
            size : size,
            resolve : {
                chargetype : function() {
                    return $scope.chargeType;
                }
            }
        });

        modalInstance.result.then(function(selectedItem) {
            $scope.selected = selectedItem;
        }, function() {
            $log.info('Modal dismissed at: ' + new Date());
        });
    };

    $scope.edit = true;
    $scope.editRowBtn = function(id) {
        $location.path('/portTariffList/edit/' + id);

    }

    $scope.getDropdownvalue();

    $scope.onUpdate = function(porttariff) {
		
		if($scope.hasSaveAsNewClicked) {
			logger.logWarning("Please Refresh to Update after Save As New!");
			return;
		}

        $scope.searchObject = {
	
			porttariffId : '',
            chargeType : '',
            port : '',
            validTo : '',
            validFrom : '',
            directCalc : '0',
            displayOrder : '0',
            calcutetype : $scope.calcutetype,
            detailData : [],
            rebate:'N'
        }
        if ($stateParams.porttariffId) {
    $scope.searchObject.porttariffId = $stateParams.porttariffId;
    console.log("Assigned porttariffId:", $scope.searchObject.porttariffId);
} else {
    console.log("porttariffId is null or undefined");
}

        $scope.data = [];
        if ($scope.calcutetype == 'slab') {

            $scope.data = $('#handsonslab').handsontable("getData")
          
        } else if ($scope.calcutetype == 'flat') {
            $scope.data = $('#handsonflat').handsontable("getData");
          
        } else if ($scope.calcutetype == 'increamental') {
            $scope.data = $('#handsonIncreamentslab').handsontable("getData");

        }
        console.log($scope.data);
        var s1 = "";
        $scope.validated = true;
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];
        if (porttariff.port.portCode == undefined || porttariff.port.portCode == '') {
            s1 += "<li>Port!</li>";
            error.push('Port');
        }
        if (porttariff.currency.currency == undefined || porttariff.currency.currency == '') {
            s1 += "<li>Currency!</li>";
            error.push('Port');
        }
        if (porttariff.chargeType.chargesname == undefined || porttariff.chargeType.chargesname == '') {
            s1 += "<li>Charge Type!</li>";
            error.push('Port');
        }
        if (error.length >= 1) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        }
        porttariff.validFrom = $('#validFrom').val();
        porttariff.validTo = $('#validTo').val();
        if (error.length == 0) {

            var handson = [];
            if (porttariff.chargeType != '' && porttariff.chargeType != null)
                $scope.searchObject.chargeType = porttariff.chargeType.chargesname;

            if (porttariff.port != '' && porttariff.port != null)
                $scope.searchObject.port = porttariff.port.portCode;

            if (porttariff.currency != '' && porttariff.currency != null)
                $scope.searchObject.currency = porttariff.currency.currency;

            if (porttariff.validFrom != '' && porttariff.validFrom != null)
                $scope.searchObject.validFrom = $filter('date')(porttariff.validFrom, 'dd/MM/yyyy');
                
            if (porttariff.validTo != '' && porttariff.validTo != null)
                $scope.searchObject.validTo = $filter('date')(porttariff.validTo, 'dd/MM/yyyy');

            if (porttariff.directCalc != '' && porttariff.directCalc != null)
                $scope.searchObject.directCalc = porttariff.directCalc;

            if (porttariff.displayOrder != '' && porttariff.displayOrder != null)
                $scope.searchObject.displayOrder = porttariff.displayOrder;

            $scope.searchObject.serviceTax = porttariff.serviceTax;
            $scope.searchObject.rebate = porttariff.rebate;
            $scope.searchObject.detailData = $scope.data;

            var from = porttariff.validFrom.split("/");
            var date1 = new Date(from[2], from[1] - 1, from[0]);

            // var date1 = new Date(porttariff.validFrom);
            var date2 = new Date();
            var diff = 0;
            if (date1 > date2) {
                diff = date1.getTime() - date2.getTime();
            } else {
                diff = date2.getTime() - date1.getTime();
            }
            ///////////////////////////////////////////////////////////////
            
            var from = porttariff.validTo.split("/");
            var date1 = new Date(from[2], from[1] - 1, from[0]);

            // var date1 = new Date(porttariff.validFrom);
            var date2 = new Date();
            var diff = 0;
            if (date1 > date2) {
                diff = date1.getTime() - date2.getTime();
            } else {
                diff = date2.getTime() - date1.getTime();
            }
            
            ///////////////////////////////////////////////////////////////
            var days = Math.abs(diff / (1000 * 60 * 60 * 24));
            //   if(days<60){
            $http.post('app/portTariff/updatee', $scope.searchObject).success(function(data) {
                if (data == true) {
                    $scope.calcutetype = 'flat';
                    $scope.handsondata = [ {
                        slabon1 : '',
                        from : 0.0,
                        to : 1000000.0,
                        chargeunit : 0.0,
                        operation : '',
                        slabon2 : '',
                        operation2 : '',
                        slabon3 : ''
                    } ];
                    $scope.handsonFlatdata = [ {
                        chargeunit : 0.0,
                        operation1 : '',
                        slabon1 : '',
                        operation2 : '',
                        slabon2 : ''
                    } ];
                    $scope.handsondataIncreament = [ {
                        slabon1 : '',
                        from : 0.0,
                        to : 1000000.0,
                        chargeunit : 0.0,
                        operation1 : '',
                        slabon2 : '',
                    } ];
                    hideActiveIncreamentPapers($scope.handsondataIncreament);
                    hideActiveFlatPapers($scope.handsonFlatdata)
                    hideActivePapers($scope.handsondata);
                    $scope.search(porttariff.port.portCode);
                    $scope.slabhandson = [];
                    $scope.porttariff = {
						porttariffId : '',
                        chargeType : '',
                        currency : '',
                        directCalc : "",
                        displayOrder : "",
                        port : porttariff.port,
                        slab : "",
                        serviceTax : "Y",
                        validFrom : '',
                         validTo : ''
                    };
                    
                    if ($stateParams.porttariffId) {
    $scope.porttariff.porttariffId = $stateParams.porttariffId;
    console.log("Assigned porttariffId:", $scope.porttariff.porttariffId);
} else {
    console.log("porttariffId is null or undefined");
}
                    logger.logSuccess("Data Saved Successfully");
                    /*$location.path('/portTariffList/add');*/
					$state.reload();
                } else {
                    logger.logSuccess("Error Please Try Again!");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        }
    }
    $scope.onSelectPort = function($item, $model, $label) {
        $scope.search($item.portCode);

    };

	$scope.startsWith = function(viewValue) {
	  return function(item) {
	    return item.chargesname.toLowerCase().indexOf(viewValue.toLowerCase()) === 0;
	  };
	};

    $scope.addslobOn = function(porttariff) {
        var filtereslab = [];
        if (porttariff.slab.slabCode != undefined && porttariff.slab.slabCode != "") {
            filtereslab = $filter('filter')($scope.slabhandson, {
                slabCode : porttariff.slab.slabCode
            });
        }

        if (porttariff.slab.slabCode == undefined || porttariff.slab.slabCode == "") {
            logger.logError("Please select slab on");
            return false;
        } else if (filtereslab.length >= 1) {

            logger.logError("Please select other slab on");
            return false;
        } else {

            var slab = porttariff.slab;
            var incremental = porttariff.incremental;
            $scope.slabhandson.push(porttariff.slab);
            $scope.handsondata = [ {
                slabon : porttariff.slab.slabCode,
                increamental : incremental,
                from : 0.0,
                to : 1000000.0,
                chargeunit : 0.0,
                minimum : 0.0,
                isActive : false
            } ];

            hideActivePapers($scope.slabhandson.length - 1, $scope.handsondata);

            porttariff.slab = '';

        }
    }
    $scope.search = function(port) {
        $scope.searchObject = {
            validFrom : '',
            validTo : '',
            port : '',
            copyPort : '',
            chargeType : '',

        };
        $scope.rowCollection = [];

        if (port != '' && port != null)
            $scope.searchObject.port = port;

        console.log($scope.searchObject);
        $http.post('app/portTariff/view', $scope.searchObject).success(function(data) {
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

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lPortTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lPortTariffBean);

        }
    };

    $scope.cancel = function() {
        $location.path('/portTariffList/list');
    };

    $scope.addHandsonRow = function(index, data) {
        var json = {};
        var griddata = [];

        griddata.push(data[0]);
        angular.forEach(data, function(d, indx) {
            if (indx != 0) {
                var json = {};
                json['from'] = data[indx - 1].to + 1;
                json['to'] = data[indx - 1].to + 1000;
                json['chargeunit'] = data[indx].chargeunit;
                json['minimum'] = data[indx].minimum;
                json['isActive'] = false;
                json['slabon'] = data[indx - 1].slabon;
                json['increamental'] = data[indx - 1].increamental;
                griddata.push(json);
            }

        });
        hideActivePapers(index, griddata);
    }
    $scope.addCharge = function(index) {

        var griddata = [];
        var data = $("#handson" + index).handsontable("getData");
        griddata.push(data[0]);
        angular.forEach(data, function(d, indx) {
            if (indx != 0) {
                var json = {};
                json['from'] = data[indx - 1].to + 1;
                json['to'] = data[indx - 1].to + 1000;
                json['chargeunit'] = data[indx].chargeunit;
                json['minimum'] = data[indx].minimum;
                json['slabon'] = data[indx - 1].slabon;
                json['increamental'] = data[indx - 1].increamental;
                json['isActive'] = false;
                griddata.push(json);
            }

        });
        var json = {};
        json['from'] = data[data.length - 1].to + 1;
        json['to'] = data[data.length - 1].to + 1000;
        json['chargeunit'] = 0.0;
        json['minimum'] = 0.0;
        json['isActive'] = false;
        json['slabon'] = data[data.length - 1].slabon;
        json['increamental'] = data[data.length - 1].increamental;
        griddata.push(json);
        console.log(griddata);

        hideActivePapers(index, griddata);
    };

    $scope.deleteCharge = function(index) {

        var griddata = [];
        var data = $("#handson" + index).handsontable("getData");

        angular.forEach(data, function(d, indx) {
            if (!d.isActive) {
                griddata.push(d);
            }

        });
        $scope.addHandsonRow(index, griddata);

    };
    $scope.deleteRow = function(id, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portTariff/deletePortTariff';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Port Tariff Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Port Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Tariff!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    function hideActivePapers(data) {

        var data = $scope.handsondata;
        var hot = $("#handsonslab").handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [/* "Use slab",*/"Slab On", "From", "To", "Charge Unit", "Operation", "Value On", "Operation", "Value On","Min Value" ],
            colWidths : [ 80, 80, 80, 80, 80, 80, 80, 80, 80 ],
            columns : [ /*{
                           "data" : "isActive",
                           "type" : "checkbox"
                       },{
                           "data" : "use",
                           "type" : 'dropdown',
                           "source" : ['YES','No'] ,
                          
                       },*/{

                /* editor: 'select2',
                 renderer: customDropdownRenderer,
                 width: '200px',
                 select2Options: { 
                      data: $scope.slabOn,
                      dropdownAutoWidth: true,                        
                      width: 'resolve'
                  }*/
                "data" : "slabon1",
                "type" : 'autocomplete',
                "source" : $scope.slabOn

            }, {
                "data" : "from",
                "format" : "0.0",
                "type" : "numeric",

            }, {
                "data" : "to",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "chargeunit",
                "format" : "0.0000",
                "type" : "numeric"
            }, {
                "data" : "operation",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon2",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
            /*  "data" : "directValue",
              "format" : "0.0000",
              "type" : "numeric"*/
            }, {
                "data" : "operation2",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon3",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
            /*  "data" : "directValue",
              "format" : "0.0000",
              "type" : "numeric"*/
            }, {
                "data" : "minimumvalue",
                "format" : "0.0000",
                "type" : "numeric"
            } ],
            autoWrapRow : true,
            contextMenu : true,
            onChange : function(changes, source) {
            },
            onSelection : function(row, col, row2, col2) {
                if (row != 0) {
                    $('#handsonslab').handsontable('setDataAtCell', row, 0, $("#handsonslab").handsontable("getData", row - 1, 0, row - 1, 0)[0][0], 'convert');
                    $('#handsonslab').handsontable('setDataAtCell', row, 1, $("#handsonslab").handsontable("getData", row - 1, 2, row - 1, 2)[0][0] + 1, 'convert');
                    if ($("#handsonslab").handsontable("getData", row, 2, row, 2)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 2, row, 2)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 2, 1000000, 'convert');

                    if ($("#handsonslab").handsontable("getData", row, 3, row, 3)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 3, row, 3)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 3, 0.0, 'convert');

                    if ($("#handsonslab").handsontable("getData", row, 4, row, 4)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 4, row, 4)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 4, $("#handsonslab").handsontable("getData", row - 1, 4, row - 1, 4)[0][0], 'convert');

                    if ($("#handsonslab").handsontable("getData", row, 5, row, 5)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 5, row, 5)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 5, $("#handsonslab").handsontable("getData", row - 1, 5, row - 1, 5)[0][0], 'convert');

                    if ($("#handsonslab").handsontable("getData", row, 6, row, 6)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 6, row, 6)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 6, $("#handsonslab").handsontable("getData", row - 1, 6, row - 1, 6)[0][0], 'convert');

                    if ($("#handsonslab").handsontable("getData", row, 7, row, 7)[0][0] == '' || $("#handsonslab").handsontable("getData", row, 7, row, 7)[0][0] == null)
                        $('#handsonslab').handsontable('setDataAtCell', row, 7, $("#handsonslab").handsontable("getData", row - 1, 7, row - 1, 7)[0][0], 'convert');
                }

            },
            afterChange : function(changes, source) {
                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                }
            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                /*   if (r >0 && (c === 1 || c === 0))
                       cellProperties.readOnly = true;
                 */

                return cellProperties;
            }

        });

    }
    function customDropdownRenderer(instance, td, row, col, prop, value, cellProperties) {
        var selectedId;
        for (var index = 0; index < $scope.slabOn.length; index++) {
            if (value === $scope.slabOn[index].id) {
                selectedId = $scope.slabOn[index].id;
                console.log($scope.slabOn[index].text);
                arguments[5] = $scope.slabOn[index].text;
            }
        }
        console.log(arguments);
        Handsontable.TextCell.renderer.apply(this, arguments);

    }
    function hideActiveIncreamentPapers(data) {

        var data = $scope.handsondata;
        var hot = $("#handsonIncreamentslab").handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [/* "Use slab",*/"Slab On", "From", "To", "Charge Unit" ,"Operation", "Value On"],
            colWidths : [ 80, 80, 80, 80,80,80 ],
            columns : [ {

                "data" : "slabon1",
                "type" : 'autocomplete',
                "source" : $scope.slabOn

            }, {
                "data" : "from",
                "format" : "0.0",
                "type" : "numeric",

            }, {
                "data" : "to",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "chargeunit",
                "format" : "0.0000",
                "type" : "numeric"
            }, {
                "data" : "operation1",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon2",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
           
            } ],
            autoWrapRow : true,
            contextMenu : true,
            onSelection : function(row, col, row2, col2) {
                if (row != 0) {
                    $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 0, $("#handsonIncreamentslab").handsontable("getData", row - 1, 0, row - 1, 0)[0][0], 'convert');
                    $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 1, $("#handsonIncreamentslab").handsontable("getData", row - 1, 2, row - 1, 2)[0][0] + 1, 'convert');
                    if ($("#handsonIncreamentslab").handsontable("getData", row, 2, row, 2)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 2, row, 2)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 2, 1000000, 'convert');

                    if ($("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 3, 0.0, 'convert');
                    
                    if ($("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 3, row, 3)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 3, 0.0, 'convert');

                    if ($("#handsonIncreamentslab").handsontable("getData", row, 4, row, 4)[0][0] == '' || $("#handsonIncreamentslab").handsontable("getData", row, 4, row, 4)[0][0] == null)
                        $('#handsonIncreamentslab').handsontable('setDataAtCell', row, 4, $("#handsonIncreamentslab").handsontable("getData", row - 1, 4, row - 1, 4)[0][0], 'convert');

                }

            },
            afterChange : function(changes, source) {
                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                }
            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                /*   if (r >0 && (c === 1 || c === 0))
                       cellProperties.readOnly = true;
                 */

                return cellProperties;
            }

        });

    }
    function hideActiveFlatPapers(data) {

        var hot = $("#handsonflat").handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 0,
            colHeaders : [ "Charge Unit", "Operation", "Value On", "Operation", "Value On" ],
            colWidths : [ 80, 80, 80, 80, 80 ],
            columns : [ {
                "data" : "chargeunit",
                "format" : "0.0000",
                "type" : "numeric"
            }, {
                "data" : "operation1",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],

            }, {
                "data" : "slabon1",
                "type" : 'autocomplete',
                "source" : $scope.slabOn
            /*  editor: 'select2',
              renderer: customDropdownRenderer,
              width: '200px',
              select2Options: { 
                   data: $scope.slabOn,
                   dropdownAutoWidth: true,                        
                   width: 'resolve'
               }*/

            }, {
                "data" : "operation2",
                "type" : 'autocomplete',
                "source" : [ '+', '-', '*', '/', '%' ],
            }, {

                /*editor: 'select2',
                renderer: customDropdownRenderer,
                width: '200px',
                select2Options: { 
                     data: $scope.slabOn,
                     dropdownAutoWidth: true,                        
                     width: 'resolve'
                 }*/
                "data" : "slabon2",
                "type" : 'autocomplete',
                "source" : $scope.slabOn

            } ],
            autoWrapRow : true,
            contextMenu : true,
            onChange : function(changes, source) {
            },

            afterChange : function(changes, source) {
            },
            cells : function(r, c, prop) {
            }

        });

    }
    $scope.addPortTariff = function() {
        $location.path('/portTariffList/add');

    }
	
	$scope.hasSaveAsNewClicked = false;
	
	$scope.saveAsNew = function(porttariff) {
		
		$scope.hasSaveAsNewClicked = true;
		
		$scope.searchObject = {
		    chargeType : '',
            port : '',
            validTo : '',
            validFrom : '',
            directCalc : '0',
            displayOrder : '0',
            calcutetype : $scope.calcutetype,
            detailData : [],
            rebate:'N'
        }

        $scope.data = [];
        if ($scope.calcutetype == 'slab') {

            $scope.data = $('#handsonslab').handsontable("getData")

        } else if ($scope.calcutetype == 'flat') {
            $scope.data = $('#handsonflat').handsontable("getData");

        } else if ($scope.calcutetype == 'increamental') {
            $scope.data = $('#handsonIncreamentslab').handsontable("getData");

        }
        porttariff.validFrom = $('#validFrom').val();
        porttariff.validTo = $('#validTo').val();
        console.log($scope.data);
        var s1 = "";
        $scope.validated = true;
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];
        if (porttariff.port.portCode == undefined || porttariff.port.portCode == '') {
            s1 += "<li>Port!</li>";
            error.push('Port');
        }
        if (porttariff.currency.currency == undefined || porttariff.currency.currency == '') {
            s1 += "<li>Currency!</li>";
            error.push('Port');
        }
        if (porttariff.chargeType.chargesname == undefined || porttariff.chargeType.chargesname == '') {
            s1 += "<li>Charge Type!</li>";
            error.push('Port');
        }
        if (error.length >= 1) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        }

        if (error.length == 0) {

            var handson = [];
            if (porttariff.chargeType != '' && porttariff.chargeType != null)
                $scope.searchObject.chargeType = porttariff.chargeType.chargesname;

            if (porttariff.port != '' && porttariff.port != null)
                $scope.searchObject.port = porttariff.port.portCode;

            if (porttariff.currency != '' && porttariff.currency != null)
                $scope.searchObject.currency = porttariff.currency.currency;

            if (porttariff.validFrom != '' && porttariff.validFrom != null)
                $scope.searchObject.validFrom = $filter('date')(porttariff.validFrom, 'dd/MM/yyyy');

            if (porttariff.validTo != '' && porttariff.validTo != null)
                $scope.searchObject.validTo = $filter('date')(porttariff.validTo, 'dd/MM/yyyy');

            if (porttariff.directCalc != '' && porttariff.directCalc != null)
                $scope.searchObject.directCalc = porttariff.directCalc;

            if (porttariff.displayOrder != '' && porttariff.displayOrder != null) {
                $scope.searchObject.displayOrder = porttariff.displayOrder;
			} else {
				$scope.searchObject.displayOrder = '-1';
			}
            
            $scope.searchObject.detailData = $scope.data;

            var from = porttariff.validFrom.split("/");
            var date1 = new Date(from[2], from[1] - 1, from[0]);

            var date2 = new Date();
            var diff = 0;
            if (date1 > date2) {
                diff = date1.getTime() - date2.getTime();
            } else {
                diff = date2.getTime() - date1.getTime();
            }

            var from = porttariff.validTo.split("/");
            var date1 = new Date(from[2], from[1] - 1, from[0]);

            var date2 = new Date();
            var diff = 0;
            if (date1 > date2) {
                diff = date1.getTime() - date2.getTime();
            } else {
                diff = date2.getTime() - date1.getTime();
            }
			
            $scope.searchObject.serviceTax = porttariff.serviceTax;
            $scope.searchObject.rebate = porttariff.rebate;
            
            var days = Math.abs(diff / (1000 * 60 * 60 * 24));
            
            $http.post('app/portTariff/saveAsNew', $scope.searchObject).success(function(data) {
                if (data.success == true) {
                    $scope.search(porttariff.port.portCode);
                    logger.logSuccess("Data Saved Successfully");
                } else {
					if(data.message) {
						logger.logError(data.message);
					} else {
						logger.logSuccess("Error Please Try Again!");
					}
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            

        }
				
	};
});