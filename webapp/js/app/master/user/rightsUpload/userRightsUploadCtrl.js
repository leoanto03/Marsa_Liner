'use strict';
app.controller('uploadCtrl', function($scope, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, $controller, utilsService, $injector, $state, $window, $stateParams, sharedProperties, toaster) {

	$scope.userList = [];
	$scope.companyList = [];

	$scope.userBean = {
		user: '',
		companyCode: '',
		file : [],
		check: false
	};


	$scope.getUserCompanyModuleList = function() {
		$http.get('app/rightsUpload/userCompany').success(function(datas) {

			$scope.userList = datas.userList;
			$scope.companyList = datas.companyList;
		});
	};

	$scope.getUserCompanyModuleList();
    
	$scope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
		console.log($scope.excelfile);	
	}
	
	$scope.resetFile = function(){
		//document.getElementById("formReset").reset();
	
	  $(document).ready(function() {
         
              $('#formReset').val('');
           
        });
	
	}


	$rootScope.uploadFileUpload = function() {
		ngDialog.close();
		var excelfile = $scope.excelfile;
		var fileExtension = excelfile.name;
		var fName = [];
		fName = fileExtension.split(".");
		var frmData = new FormData();
		frmData.append("file", excelfile);
		frmData.append("user", $scope.userBean.user);
		frmData.append("companyCode", $scope.userBean.companyCode);
		frmData.append("uploadType", 'U');
		$.ajax({
			type: "POST",
			url: "app/rightsUpload/checkProperty",
			data: frmData,
			contentType: false,
			processData: false,
			success: function(result) {
				if (result) {
					ngDialog.open({
						scope: $scope,
						template: 'popUpCheck',
						controller: $controller('checkPropertyctrl', {
							$stateParams: $stateParams,
							$scope: $scope,
							$timeout: $timeout,
							$rootScope: $rootScope,
							$http: $http,
							$location: $location,
							logger: logger,
							utilsService: utilsService,
							$state: $state,
							$window: $window
						}),
						showClose: false,
						closeByDocument: false,
						closeByEscape: false,
						preCloseCallback: $scope.getTranslationListUtil
					});

				} else {

					for (var i = 0; i < fName.length; i++) {
						if (fName[i] == 'xlsx' || fName[i] == 'XLSX' || fName[i] == 'xls' || fName[i] == 'XLS') {
							$.ajax({
								type: "POST",
								url: "app/rightsUpload/uploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									if (result.message == "Success") {
										logger.logSuccess("Uploaded Successfully");
										$timeout(function() {
                            $scope.userBean.user = '';
							$scope.userBean.companyCode = '';
                        });	
										$scope.resetFile();

									} else if (result.message != "Success" && result.message != "Error") {
										logger.logError(result.message);
									} else {
										logger.logError("Unable generate file");
									}
								}

							});
						}

					}

				}
			}
		});


	}

});
app.controller('checkPropertyctrl', function($stateParams, $timeout,$scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {

	$scope.confirm = function() {
		var excelfile = $scope.excelfile;
		var fileExtension = excelfile.name;
		var fName = [];
		fName = fileExtension.split(".");
		for (var i = 0; i < fName.length; i++) {
			if (fName[i] == 'xlsx' || fName[i] == 'XLSX' || fName[i] == 'xls' || fName[i] == 'XLS') {
				var frmData = new FormData();
				frmData.append("file", excelfile);
				frmData.append("user", $scope.userBean.user);
				frmData.append("companyCode", $scope.userBean.companyCode);
				frmData.append("uploadType", 'U');
				$.ajax({
					type: "POST",
					url: "app/rightsUpload/uploadfile",
					data: frmData,
					contentType: false,
					processData: false,
					success: function(result) {
						if (result.message == "Success") {
							logger.logSuccess("Uploaded Successfully");
							$timeout(function() {
                            $scope.userBean.user = '';
							$scope.userBean.companyCode = '';
                        });							
							$scope.resetFile();

						} else if (result.message != "Success" && result.message != "Error") {
							logger.logError(result.message);
						} else {
							logger.logError("Unable generate file");
						}
					}

				});
			}

		}
		ngDialog.close();
	}
	
	$scope.resetFile = function(){
		//document.getElementById("formReset").reset();
	
	  $(document).ready(function() {
         
              $('#formReset').val('');
           
        });
	}
	

});
