<!-- <style> 
/* .ngdialog.ngdialog-theme-plain .ngdialog-content { */
/* 	max-width: 100%; */
/* 	width: 950px; */
/* 	position: center; */
/* 	top: 10%; */
/* 	left: 0px; */
/* 	margin-top: -50px; */
/* } */
  </style> -->
<style>
.ngdialog-content {
	width: 90% !important
}
 .example {
    padding: 10px;
    border: 1px solid #ccc;
}
#drop_zone {
    border: 2px dashed #bbb;
    -moz-border-radius: 5px;
    -webkit-border-radius: 5px;
    border-radius: 5px;
    padding: 25px;
    text-align: center;
    font: 20pt bold'Vollkorn';
    color: #bbb;
}
#drop_zone:hover {
    border: 2px dashed #666666;
    color: #666666;
}
.thumb {
    height: 75px;
    border: 1px solid #000;
    margin: 10px 5px 0 0;
}
#progress_bar {
    margin: 10px 0;
    padding: 3px;
    border: 1px solid #000;
    font-size: 14px;
    clear: both;
    opacity: 0;
    -o-transition: opacity 1s linear;
    -moz-transition: opacity 1s linear;
    -webkit-transition: opacity 1s linear;
    -ms-transition: opacity 1s linear;
}
#progress_bar.loading {
    opacity: 1.0;
}
#progress_bar .percent {
    background-color: #99ccff;
    height: auto;
    width: 0;
}
#byte_content {
    margin: 5px 0;
    max-height: 100px;
    overflow-y: auto;
    overflow-x: hidden;
}
#byte_range {
    margin-top: 5px;
}

</style>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!-- #MAIN CONTENT -->
<div class="modal-header">Info</div>
<div class="row">
	
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="form-group">
							<label class="col-md-3 control-label">File Upload </label>
							<div class="col-md-7">
								<div class="example">
									<input type="file" style="width: 0px; height: 0%;" id="files1"
										name="files1[]" multiple />
									<div id="drop_zone"
										onclick="dropzone=true; document.getElementById('files1').click();">Drop files here or click to upload</div>
									<button onclick="abortRead();">Cancel loading files</button>
									<div id="progress_bar">
										<div class="percent">0%</div>
									</div>
									<output id="file_list3"></output>
								</div>
							</div>
							<div class="col-md-2">
							</div>
						</div>
					</div>
				</div>
</div>
<div class="modal-footer">
	<center>
		<button class="btn btn-success" type="button" ng-click="saveFileUpload()">Save</button>
		<button class="btn btn-danger" type="button" ng-click="cancelfileUpload()">Cancel</button>
	</center>
</div>