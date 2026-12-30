<style>
input {
	box-sizing: border-box;
	font-family: inherit;
	width: 100%;
	border: 1px solid lightgray;
	border-radius: 3px;
	background: snow;
	color: lightgray;
	font-size: 20px;
}

.ngdialog-content {
    
   height: 446px;
    width: 50% !important;
    
}
 .ui-jqgrid{
    position: relative;
   	margin: 0;
   	overflow:visible;
} 

.ngdialog {
    z-index: 1 ;
}

.selectivity-backdrop {
    background: transparent;
    position: fixed;
     z-index:0 !important;
    top: 0;
    right: 0;
    bottom: 0;
    left: 0;
}

.terri-table th, .terri-table  td {
    border: 1px solid black;
    width: 50% !important;
    text-align: center;
}


</style>



<div id="content">
	<!-- widget grid -->
	<section data-widget-grid id="widget-grid">
		
		<div class="col-md-12" style="padding: 10px;background: #1c0669;color: #fff;">
					<div class="col-md-6"> 	
						<h2 class="padding-top-5" style="padding-left: 8px;"> Customer Meeting Details</h2> 
					</div>	
					<div class="col-md-6">
						<span style="float:right;"><i class="fa fa-window-close" style="cursor: pointer;" 
								ng-click="cancel()"></i></span>
				   </div>	
			</div>	   
			<br><br>
				   	
					<div role="content">
						<div class="widget-body">
							<form class="form-horizontal" name="pluginform">
					
							<div st-table="displayedCollection" st-safe-src="rowCollection"
								style="border: 5px solid #ccc0 !important;">
								
								<div class="panel-body padding-10">
			
				<table
					class="terri-table">
					<thead class="" style="background-color: #e2e2e2;">
						<tr>
							
							<th>Objective</th>
							<th>Next Call Date </th>
							
						</tr>
					</thead>
					<tbody class="">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="territory in displayedCollection">
							
							<td class="">{{territory.objective}}</td>
							<td class="">{{territory.nextCall}}</td>
							
							
								
						</tr>
					</tbody>
				</table>
			
			
		</div>
					
					
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="content">
										<div class="form-actions">
											<div class="row">

												<div class="col-md-12">
								<button class="btn btn-danger" type="button"
								data-ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
												</div>
											</div>
										</div>
									</div>
								</div>
							
								
						</div>
							
							</form>
							<br>

							
							





						</div>
						
					</div>

					
			
				
				</section>
				</div>
				
