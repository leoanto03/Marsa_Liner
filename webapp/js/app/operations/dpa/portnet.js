'use strict';

app.controller('portnetCtrl', function($scope,$state, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, 
        utilsService, $window, $controller) {

     $scope.itemsByPage = 150;
    $scope.port = '';
    $scope.portList = [];
    $('#voyageCode').selectivity({
        ajax : {
            url : 'app/portnet/voyage',
            dataType : 'json',
            minimumInputLength : 3,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    voyage : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text,
                    sector : item.sectorCode
                };
            },
            results : function(data, offset) {
                return {
                    results : data.commonUtilityBean,
                    more : (offset + data.commonUtilityBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        showSearchInputInDropdown : false,
        placeholder : ' ',
        templates : {
            resultItem : function(item) {
                return (

                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + item.text + '</l>' + '</div>'

                );
            }
        }
    });

    $('#voyageCode').on('selectivity-selected', function(obj) {

        $('#servicecode').html(obj.item.sector);

        $http.post('app/portnet/voyagePort', obj.id).success(function(data) {

            $scope.portList = data.commonUtilityBean;

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }).find(':text').blur(function() {
        var value = $(this).val();
        if (value.length == 0) {
            $('#servicecode').html('');
        }
    });


    //Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
    });

    $scope.voyage = '';
    $scope.vessel = '';
    $scope.voyageList = [];
    $scope.vesselList = [];
    $scope.$watch('voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.portList = [];
            $scope.port = '';
            $http.post('app/portnet/voyagePort', newValue).success(function(datas) {
                $scope.portList = datas.commonUtilityBean;
            }).error(function(data) {

            });
        } else {
            $scope.portList = [];
            $scope.port = '';
        }
    });

    $scope.$watch('vessel', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {
            $scope.portList = [];
            $scope.port = '';
            $scope.voyageList = [];
            $scope.voyage = '';
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        } else {
            $scope.portList = [];
            $scope.port = '';
            $scope.voyageList = [];
            $scope.voyage = '';
        }

    });
    $scope.rowCollection = [];
    $http.post('app/portnet/portNetData').success(function(data) {
        $scope.rowCollection = data.lPortNetBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $scope.uploadFileUpload = function() {
        $('#importbutton').attr('disabled',true);
        ngDialog.close();
        if($scope.excelfile!=undefined && $scope.excelfile!='' ){
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "XLS" || fName[i] == "XLSX" || fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/portnet/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        if (result.success) {
                            logger.logSuccess(result.message);
                            $state.reload();
                            $('#importbutton').attr('disabled',false);
                        } else {
                            logger.logError(result.message);
                            $('#importbutton').attr('disabled',false);
                        }
                      
                    }

                });
            }

        }
    }
        else{
            logger.logError("Please select file");
            $('#importbutton').attr('disabled',false);
        }
    }
    
    $scope.search=function(){
        $scope.obj={
                voyage:$scope.voyage,
                vessel:$scope.vessel,
                port:$scope.port
                
        }
        $http.post('app/portnet/searchGridPortNetData',$scope.obj).success(function(data) {
            $scope.rowCollection = data.lPortNetBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.deleteRow = function(obj, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portnet/deletePortNet';
            $http({
                url : myURL,
                data : obj,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data.success == true) {
                    var tableData = $scope.rowCollection;
                    $scope.result = [];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.polseq == obj.polseq && row.pol == obj.pol && row.voyage == obj.voyage) {
                            console.log('if' + row.polseq + '-' + row.pol + '-' + row.voyage)
                        } else {
                            console.log('else---' + row.polseq + '-' + row.pol + '-' + row.voyage)
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection = $scope.result;
                    logger.logSuccess("Port Net Deleted Successfully");
                } else {
                    logger.logError("Error in Delete Port net!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port net!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    

    $scope.algorithmView = function(){
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
    
});
app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
