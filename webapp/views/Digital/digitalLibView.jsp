<style>
	.icon-add{
	display: inline-block !important;
	text-align: left !important;
	}
	#digital-tree-left-bar{
		background: #e2e2e2; /* Old browsers */
		/* IE9 SVG, needs conditional override of 'filter' to 'none' */
		background: url(data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiA/Pgo8c3ZnIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgdmlld0JveD0iMCAwIDEgMSIgcHJlc2VydmVBc3BlY3RSYXRpbz0ibm9uZSI+CiAgPGxpbmVhckdyYWRpZW50IGlkPSJncmFkLXVjZ2ctZ2VuZXJhdGVkIiBncmFkaWVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgeDE9IjAlIiB5MT0iMCUiIHgyPSIwJSIgeTI9IjEwMCUiPgogICAgPHN0b3Agb2Zmc2V0PSIwJSIgc3RvcC1jb2xvcj0iI2UyZTJlMiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUwJSIgc3RvcC1jb2xvcj0iI2RiZGJkYiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUxJSIgc3RvcC1jb2xvcj0iI2QxZDFkMSIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjEwMCUiIHN0b3AtY29sb3I9IiNmZWZlZmUiIHN0b3Atb3BhY2l0eT0iMSIvPgogIDwvbGluZWFyR3JhZGllbnQ+CiAgPHJlY3QgeD0iMCIgeT0iMCIgd2lkdGg9IjEiIGhlaWdodD0iMSIgZmlsbD0idXJsKCNncmFkLXVjZ2ctZ2VuZXJhdGVkKSIgLz4KPC9zdmc+);
		background: -moz-linear-gradient(top, #e2e2e2 0%, #dbdbdb 50%, #d1d1d1 51%, #fefefe 100%); /* FF3.6+ */
		background: -webkit-gradient(linear, left top, left bottom, color-stop(0%,#e2e2e2), color-stop(50%,#dbdbdb), color-stop(51%,#d1d1d1), color-stop(100%,#fefefe)); /* Chrome,Safari4+ */
		background: -webkit-linear-gradient(top, #e2e2e2 0%,#dbdbdb 50%,#d1d1d1 51%,#fefefe 100%); /* Chrome10+,Safari5.1+ */
		background: -o-linear-gradient(top, #e2e2e2 0%,#dbdbdb 50%,#d1d1d1 51%,#fefefe 100%); /* Opera 11.10+ */
		background: -ms-linear-gradient(top, #e2e2e2 0%,#dbdbdb 50%,#d1d1d1 51%,#fefefe 100%); /* IE10+ */
		background: linear-gradient(to bottom, #e2e2e2 0%,#dbdbdb 50%,#d1d1d1 51%,#fefefe 100%); /* W3C */
		filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#e2e2e2', endColorstr='#fefefe',GradientType=0 ); /* IE6-8 */
		border: 1px solid rgba(97, 91, 91, 0.26);
		box-shadow: 3px 3px 3px #dedede;
	}

	.context-menu-list{
		width: 150px !important;
	}
	.context-menu-list .context-menu-item{
		width: 120px;
		line-height: 13px;
	}
	.context-menu-list .context-menu-item > span{
	word-wrap: break-word;}
	.context-menu-item.icon{
		background-position: 3px 3px;
	}
	.context-menu-item{
		padding: 5px 2px 4px 24px;
	}
	.action-cls{
		border-top: 0px !important;
	}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  				<div class="panel-body">
   <section widget-grid id="widget-grid">
    <div class="row">
      <div class="panel-body">
      <article class="col-sm-12">
       <div id="left" class="col-md-5">
	        <div id="digital-tree-left-bar">
			    <div class="tree">
				</div>
		   </div>
       </div>
       <div id="right" class="col-md-7">
        	<div id="menuFormDiv">
				<form name="digitalLibraryForm" class="form-horizontal" novalidate>
					<div class="col-sm-12 col-md-12 col-lg-12">
					    <div class="row">
						    <fieldset>
								<!-- <div class="col-sm-12 col-md-12 col-lg-12">
									<div class="form-group">
										<label class="col-md-4 control-label" >Search </label>
										<div class="col-md-6">
											<input class="form-control input-sm" type ="text" name="foldersrch" id ="foldersrch" style="float: right;"/>
										</div>
									</div>
								</div> -->

								<div class="form-group" style="padding: 10px 0px 0px 25px;">
									<div id="mastermenu" ></div>
								</div>

							</fieldset>
					    </div>
				    </div>
			    </form>
		    </div>

		    <div id="addFormDiv">
				<form name="addMenuForm" class="form-horizontal" >
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="row">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Menu Name <span
										style="color: red;"></span></label>
									<div class="col-md-6">
										<input class="form-control input-sm" type="text" id="menuName" name="menuName" data-ng-model="library.menuName">
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="form-actions action-cls">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success" type="button" data-ng-if="!edit"
									data-ng-click="save()">
									<i class="fa fa-save"></i> Save
								</button>
								<button class="btn btn-success" type="button" data-ng-if="edit"
									data-ng-click="save()">
									<i class="fa fa-save"></i> Update
								</button>
								<button class="btn btn-danger" data-ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>
				</form>
			</div>
       </div>
        </article>
      </div>
    </div>
   </section>
 </div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>

<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="addfile" onchange="angular.element(this).scope().fileOnChange(this)"  />
    </div>
   </div>
  </div>
  <div class="modal-footer">
   <button class="btn btn-info" type="button" ng-click="uploadFile()">OK</button>
   <button class="btn btn-danger" ng-click="cancelDialog()">Cancel</button>
  </div>
</script>